package com.example.rbtapp;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;

public class CreateMeasurement extends BaseActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    Toolbar toolbar;
    ImageView btn1,terrain,info,fltr,layer,refresh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_measurement);

        toolbar = findViewById(R.id.toolbar);
        terrain = findViewById(R.id.terrain);
        info = findViewById(R.id.info);
        fltr = findViewById(R.id.fltr);
        layer = findViewById(R.id.layer);
        btn1 = findViewById(R.id.btn1);
        refresh = findViewById(R.id.refresh);
        setSupportActionBar(toolbar);

        terrain.setOnClickListener(v -> { if (mMap == null) return;

            String[] mapTypes = {"Normal", "Satellite", "Terrain", "Hybrid"};

            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
            builder.setTitle("Select Map Type")
                    .setItems(mapTypes, (dialog, which) -> {
                        switch (which) {
                            case 0: mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL); break;
                            case 1: mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE); break;
                            case 2: mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN); break;
                            case 3: mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID); break;
                        }
                    })
                    .show();
        });
        info.setOnClickListener(v -> { /* Layer toggle */ });
        fltr.setOnClickListener(v -> { /* Clear map */ });
        layer.setOnClickListener(v -> { /* Refresh map */ });
        btn1.setOnClickListener(v -> { /* Zoom in */ });
        refresh.setOnClickListener(v -> { /* Zoom out */ });

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Create Measurement");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // 👈 THIS SHOWS BACK ARROW
        }

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {

        mMap = googleMap;

        // Enable location layer (blue dot)
        if (checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            mMap.setMyLocationEnabled(true);

            // Show built-in button
            mMap.getUiSettings().setMyLocationButtonEnabled(true);
        } else {
            // Request permission
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
        }

        // Enable built-in compass
        mMap.getUiSettings().setCompassEnabled(true);

        // Enable zoom controls (optional)
        mMap.getUiSettings().setZoomControlsEnabled(true);
    }
}
