package com.example.rbtapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;

public class CableBlowing extends BaseActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    Toolbar toolbar;
    ImageView btn1,terrain,info,fltr,layer,refresh,maptypeclose,closesplitentry;
    LinearLayout bottombar,bottomBarSplitPoint,bottomBarSplitEntry;
    Button btnCableBlowing,btnstrtsplit,btnstrtexisting,btnendsplit,btnendexisting;
    TextView entrysplitid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cable_blowing);

        toolbar = findViewById(R.id.toolbar);
        terrain = findViewById(R.id.terrain);
        info = findViewById(R.id.info);
        fltr = findViewById(R.id.fltr);
        layer = findViewById(R.id.layer);
        btn1 = findViewById(R.id.btn1);
        refresh = findViewById(R.id.refresh);
        bottombar = findViewById(R.id.bottomBar);
        btnCableBlowing = findViewById(R.id.btnCableBlowing);
        bottomBarSplitPoint = findViewById(R.id.bottomBarSplitPoint);
        bottomBarSplitEntry = findViewById(R.id.bottomBarSplitEntry);
        entrysplitid = findViewById(R.id.entrysplitid);
        btnstrtsplit = findViewById(R.id.btnstrtsplit);
        btnstrtexisting = findViewById(R.id.btnstrtexisting);
        btnendsplit = findViewById(R.id.btnendsplit);
        btnendexisting = findViewById(R.id.btnendexisting);
        closesplitentry = findViewById(R.id.closesplitentry);
        setSupportActionBar(toolbar);

        btnstrtsplit.setOnClickListener(v -> {
            View view = getLayoutInflater().inflate(R.layout.bottom_split_options, null);
            BottomSheetDialog dialog = new BottomSheetDialog(this);
            dialog.setContentView(view);
            dialog.show();

            view.findViewById(R.id.optionNew).setOnClickListener(v1 -> {
                dialog.dismiss();
                bottomBarSplitPoint.setVisibility(View.GONE);
                bottomBarSplitEntry.setVisibility(View.VISIBLE);
                entrysplitid.setText("Place your Manhole on the trench");
            });

            view.findViewById(R.id.optionExisting).setOnClickListener(v2 -> {
                dialog.dismiss();
                bottomBarSplitPoint.setVisibility(View.GONE);
                bottomBarSplitEntry.setVisibility(View.VISIBLE);
                entrysplitid.setText("Select your existing Manhole from the map");
            });

            view.findViewById(R.id.btnCancel).setOnClickListener(v3 -> {
                dialog.dismiss();
            });
        });

        btnendsplit.setOnClickListener(v -> {
            View view = getLayoutInflater().inflate(R.layout.bottom_split_options, null);
            BottomSheetDialog dialog = new BottomSheetDialog(this);
            dialog.setContentView(view);
            dialog.show();

            view.findViewById(R.id.optionNew).setOnClickListener(v1 -> {
                dialog.dismiss();
                bottomBarSplitPoint.setVisibility(View.GONE);
                bottomBarSplitEntry.setVisibility(View.VISIBLE);
                entrysplitid.setText("Place your Manhole on the trench");
            });

            view.findViewById(R.id.optionExisting).setOnClickListener(v2 -> {
                dialog.dismiss();
                bottomBarSplitPoint.setVisibility(View.GONE);
                bottomBarSplitEntry.setVisibility(View.VISIBLE);
                entrysplitid.setText("Select your existing Manhole from the map");
            });

            view.findViewById(R.id.btnCancel).setOnClickListener(v3 -> {
                dialog.dismiss();
            });
        });


        closesplitentry.setOnClickListener(v -> {
            bottomBarSplitEntry.setVisibility(View.GONE);
            bottomBarSplitPoint.setVisibility(View.VISIBLE);
        });

        btnstrtexisting.setOnClickListener(v -> {
            bottomBarSplitPoint.setVisibility(View.GONE);
            bottomBarSplitEntry.setVisibility(View.VISIBLE);
            entrysplitid.setText("Select your existing Start Pit entity marker from the map");

        });

        btnendexisting.setOnClickListener(v -> {
            bottomBarSplitPoint.setVisibility(View.GONE);
            bottomBarSplitEntry.setVisibility(View.VISIBLE);
            entrysplitid.setText("Select your existing End Pit entity marker from the map");

        });

        btnCableBlowing.setOnClickListener(v -> {

            if (bottomBarSplitPoint.getVisibility() == View.GONE) {
                bottomBarSplitPoint.setVisibility(View.VISIBLE);
                bottombar.setVisibility(View.GONE);

            } else {
                bottomBarSplitPoint.setVisibility(View.GONE);
                bottombar.setVisibility(View.VISIBLE);
            }

        });


        layer.setOnClickListener(v -> {
            Intent intent = new Intent(CableBlowing.this, NetworkLayerActivity.class);
            intent.putExtra("type", "cable");
            startActivity(intent);
        });

        fltr.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            LayoutInflater inflater = getLayoutInflater();
            View dialogView = inflater.inflate(R.layout.dialog_legend, null);

            builder.setView(dialogView);

            AlertDialog dialog = builder.create();
            dialog.show();

            ImageView close = dialogView.findViewById(R.id.btnClose);

            close.setOnClickListener(v1 -> dialog.dismiss());

        });

        terrain.setOnClickListener(v -> {
            if (mMap == null) return;

            com.google.android.material.bottomsheet.BottomSheetDialog dialog =
                    new com.google.android.material.bottomsheet.BottomSheetDialog(this);

            View view = getLayoutInflater().inflate(R.layout.map_type, null);
            dialog.setContentView(view);

            // ✅ CLOSE BUTTON
            maptypeclose = view.findViewById(R.id.maptypeclose);
            maptypeclose.setOnClickListener(v1 -> dialog.dismiss());

            // Map Types
            view.findViewById(R.id.typeDefault).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
                dialog.dismiss();
            });

            view.findViewById(R.id.typeSatellite).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
                dialog.dismiss();
            });

            view.findViewById(R.id.typeHybrid).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
                dialog.dismiss();
            });

            view.findViewById(R.id.typeTerrain).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
                dialog.dismiss();
            });

            view.findViewById(R.id.typeNone).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
                dialog.dismiss();
            });

            view.findViewById(R.id.typeTraffic).setOnClickListener(v1 -> {
                boolean enabled = mMap.isTrafficEnabled();
                mMap.setTrafficEnabled(!enabled);
            });

            dialog.show();
        });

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
