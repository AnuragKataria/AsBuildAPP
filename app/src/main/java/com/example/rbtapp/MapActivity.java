package com.example.rbtapp;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout; // Import RelativeLayout
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MapActivity extends BaseActivity implements OnMapReadyCallback {
    private static final int REQ_PERM = 1001;

    private View mapFragmentView; // Reference to the map fragment's root view for visibility/size control

    private FusedLocationProviderClient fusedLocationClient;
    private Location lastSavedLocation = null;
    private static final float DIST_THRESHOLD_M = 5f; // capture after 5 meters

    private GoogleMap googleMap;
    private Polyline polyline;
    private List<LatLng> pathPoints = new ArrayList<>();
    private Marker movingMarker;


    private long currentTripId = -1;
    private Button pauseTripBtn;
    private Executor ioExecutor = Executors.newSingleThreadExecutor();
    private boolean isTripeStarted = false;
    private LatLng routeStartPoint = null;

    // Helper dimensions
    private int dp200;
    private int dp12;
    private int matchParent;
    String stateCode = "", distCode = "", blockCode = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        Intent intent = getIntent();
        if (intent != null) {
            stateCode = intent.getStringExtra("state_code");
            distCode = intent.getStringExtra("dist_code");
            blockCode = intent.getStringExtra("block_code");
        }

        Window window = getWindow();
        WindowCompat.setDecorFitsSystemWindows(window, true);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(true);
            insetsController.setAppearanceLightNavigationBars(true);
        }

//        previewView = findViewById(R.id.previewView);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map_fragment);
        mapFragment.getMapAsync(this);

        if (mapFragment != null) {
            mapFragmentView = mapFragment.getView(); // Get the map view reference
        }


        // Initialize helper dimensions
        dp200 = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 200, getResources().getDisplayMetrics());
        dp12 = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 12, getResources().getDisplayMetrics());
        matchParent = RelativeLayout.LayoutParams.MATCH_PARENT;

        // Ensure initial state is correct (Map full-screen, Camera hidden)
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);


        pauseTripBtn = findViewById(R.id.pauseTripBtn);
        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);
        Button btnOpenPlayback = findViewById(R.id.btnOpenPlayback);
        Button btnOpenList = findViewById(R.id.btnOpenList);

        pauseTripBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                togglePauseResume();
            }
        });

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(MapActivity.this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(MapActivity.this,
                        Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

                    checkAndRequestPermissions();

                } else {
                    LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
                    boolean isGpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
                    boolean isNetworkEnabled = locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);

                    if (!isGpsEnabled && !isNetworkEnabled) {
                        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                        startActivity(intent);
                    }
                }
            }
        });
        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isTripeStarted = false;
                isPaused = false;
                isRecording = false;
                btnStop.setVisibility(View.GONE);
                pauseTripBtn.setVisibility(View.GONE);
                btnStart.setVisibility(View.VISIBLE);
                btnOpenList.setVisibility(View.VISIBLE);
            }
        });

        checkAndRequestPermissions();

    }


    private boolean isRecording = false;
    private boolean isPaused = false;

    private void togglePauseResume() {
        if (!isRecording) return;

        if (!isPaused) {
            isPaused = true;
            stopLocationUpdates();
            pauseTripBtn.setText("Resume");
        } else {
            isPaused = false;
            startLocationUpdates();
            pauseTripBtn.setText("Pause");
        }
    }


    private void stopLocationUpdates() {
        if (fusedLocationClient != null && locationCallback != null) {
            fusedLocationClient.removeLocationUpdates(locationCallback);
        }
    }

    private void checkAndRequestPermissions() {
        List<String> perms = new ArrayList<>();
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//            perms.add(Manifest.permission.CAMERA);
//        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            perms.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            perms.add(Manifest.permission.ACCESS_COARSE_LOCATION);
        }
        if (!perms.isEmpty()) {
            ActivityCompat.requestPermissions(this, perms.toArray(new String[0]), REQ_PERM);
        }
    }

    private void startLocationUpdates() {
        LocationRequest req = LocationRequest.create()
                .setInterval(3000)
                .setFastestInterval(1000)
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        fusedLocationClient.requestLocationUpdates(req, locationCallback, getMainLooper());
    }

    private final LocationCallback locationCallback = new LocationCallback() {
        @Override
        public void onLocationResult(LocationResult locationResult) {
            for (Location loc : locationResult.getLocations()) {
                if (isRecording && !isPaused) {
                    handleNewLocation(loc);
                }


            }
        }
    };

    private void handleNewLocation(Location loc) {
        if (loc == null) return;
        if (lastSavedLocation == null || loc.distanceTo(lastSavedLocation) >= DIST_THRESHOLD_M) {
            lastSavedLocation = loc;
            LatLng latLng = new LatLng(loc.getLatitude(), loc.getLongitude());
            double altitude = loc.hasAltitude() ? loc.getAltitude() : 0.0;
            pathPoints.add(latLng);
            if (googleMap != null) {
                if (polyline == null) {
                    polyline = googleMap.addPolyline(new PolylineOptions().addAll(pathPoints).width(8f));
                } else {
                    polyline.setPoints(pathPoints);
                }
                if (movingMarker == null) {
                    movingMarker = googleMap.addMarker(new MarkerOptions().position(latLng).title("You"));
                } else {
                    movingMarker.setPosition(latLng);
                }
                googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16f));
            }
        }
    }


    @Override
    public void onMapReady(@NonNull GoogleMap map) {
        this.googleMap = map;

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            googleMap.setMyLocationEnabled(true);
        }

    }

    private void drawGeometryOnMap(String multiLineString, boolean addStartMarker, boolean addEndMarker, int lineColor, String ringNo, LatLngBounds.Builder totalBoundsBuilder) {

        multiLineString = multiLineString
                .replace("MULTILINESTRING(", "")
                .replace("(", "")
                .replace(")", "");

//        multiLineString = multiLineString.replace("MULTILINESTRING((", "").replace("))", "");
        String[] points = multiLineString.split(",");

        List<LatLng> latLngList = new ArrayList<>();
//        LatLngBounds.Builder boundsBuilder = new LatLngBounds.Builder();

        for (String point : points) {
            point = point.trim();
            String[] coords = point.split(" ");
            double lon = Double.parseDouble(coords[0]);
            double lat = Double.parseDouble(coords[1]);
            LatLng latLng = new LatLng(lat, lon);
            latLngList.add(latLng);
            totalBoundsBuilder.include(latLng);
        }

        if (!latLngList.isEmpty()) {
            // Draw polyline
            PolylineOptions polylineOptions = new PolylineOptions()
                    .addAll(latLngList)
                    .width(6f)
                    .color(lineColor);
            googleMap.addPolyline(polylineOptions);

            if (addStartMarker) {
                LatLng startPoint = latLngList.get(0);
                routeStartPoint = startPoint;
                Bitmap startMarkerBitmap = createLabeledSquareMarker("Start Point", Color.GREEN, 30, 12, Color.RED);
//                googleMap.addMarker(new MarkerOptions()
//                        .position(startPoint)
//                        .title("Start Point")
//                        .icon(BitmapDescriptorFactory.fromBitmap(startMarkerBitmap))
//                );
            }

            if (addEndMarker) {
                LatLng endPoint = latLngList.get(latLngList.size() - 1);
                Bitmap endMarkerBitmap = createLabeledSquareMarker("End Point", Color.RED, 30, 12, Color.RED);
//                googleMap.addMarker(new MarkerOptions()
//                        .position(endPoint)
//                        .title("End Point")
//                        .icon(BitmapDescriptorFactory.fromBitmap(endMarkerBitmap))
//                );
            }

            // Move camera to fit route
//            googleMap.animateCamera(CameraUpdateFactory.newLatLngBounds(boundsBuilder.build(), 100));
        }
    }

    private Bitmap createLabeledSquareMarker(String label, int squareColor, int squareSize, int textSizeSp, int textcolor) {
        // Set up text paint
        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(textcolor);
        textPaint.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, textSizeSp, Resources.getSystem().getDisplayMetrics()));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));

        // Measure text
        Rect textBounds = new Rect();
        textPaint.getTextBounds(label, 0, label.length(), textBounds);
        float textWidth = textPaint.measureText(label);
        float textHeight = textBounds.height();

        int horizontalPadding = 16; // Extra padding on sides
        int verticalPadding = 8;    // Space between text and square

        // Calculate total bitmap width and height
        int bitmapWidth = (int) (textWidth + horizontalPadding * 2);
        int bitmapHeight = (int) (textHeight + verticalPadding + squareSize + verticalPadding);

        // Create bitmap and canvas
        Bitmap bitmap = Bitmap.createBitmap(bitmapWidth, bitmapHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);

        // Draw text at top center
        float textX = bitmapWidth / 2f;
        float textY = textHeight + verticalPadding / 2f;
        canvas.drawText(label, textX, textY, textPaint);

        // Draw square below the text
        Paint squarePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        squarePaint.setColor(squareColor);
        float squareTop = textY + verticalPadding;
        float squareLeft = (bitmapWidth - squareSize) / 2f;
        float squareRight = squareLeft + squareSize;
        float squareBottom = squareTop + squareSize;
        canvas.drawRect(squareLeft, squareTop, squareRight, squareBottom, squarePaint);

        return bitmap;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        fusedLocationClient.removeLocationUpdates(locationCallback);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        for (int r : grantResults) {
            if (r != PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Please grant required permissions", Toast.LENGTH_LONG).show();
                break;
            }
        }
    }
}