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

public class CreateMeasurement extends BaseActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    Toolbar toolbar;
    ImageView btn1,terrain,info,fltr,layer,refresh,maptypeclose,btnToggleDepth,closepitentry;
    LinearLayout depthSection,trenchSection,bottombar,bottomBarPITEntry;
    Button btnDepth,btnCreateTrench,btnstrtpitnew,btnstrtpitexisting,btnendpitnew,btnendpitexisting;
    Spinner spinnerEntity;
    TextView entrypitid;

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
        depthSection = findViewById(R.id.depthSection);
        btnDepth = findViewById(R.id.btnDepth);
        trenchSection = findViewById(R.id.bottomBarCrtTrench);
        bottombar = findViewById(R.id.bottomBar);
        btnCreateTrench = findViewById(R.id.btnCreateTrench);
        btnToggleDepth = findViewById(R.id.btnToggleDepth);
        spinnerEntity = findViewById(R.id.spinnerEntity);
        entrypitid = findViewById(R.id.entrypitid);
        btnstrtpitnew = findViewById(R.id.btnstrtpitnew);
        btnstrtpitexisting = findViewById(R.id.btnstrtpitexisting);
        btnendpitnew = findViewById(R.id.btnendpitnew);
        btnendpitexisting = findViewById(R.id.btnendpitexisting);
        bottomBarPITEntry = findViewById(R.id.bottomBarPITEntry);
        closepitentry = findViewById(R.id.closepitentry);
        setSupportActionBar(toolbar);

        closepitentry.setOnClickListener(v -> {
            bottomBarPITEntry.setVisibility(View.GONE);
            trenchSection.setVisibility(View.VISIBLE);
        });

        btnstrtpitnew.setOnClickListener(v -> {
            trenchSection.setVisibility(View.GONE);
            bottomBarPITEntry.setVisibility(View.VISIBLE);
            entrypitid.setText("Place your Start Pit entity on map");

        });

        btnstrtpitexisting.setOnClickListener(v -> {
            trenchSection.setVisibility(View.GONE);
            bottomBarPITEntry.setVisibility(View.VISIBLE);
            entrypitid.setText("Select your existing Start Pit entity marker from the map");
        });

        btnendpitnew.setOnClickListener(v -> {
            trenchSection.setVisibility(View.GONE);
            bottomBarPITEntry.setVisibility(View.VISIBLE);
            entrypitid.setText("Place your new End Pit entity on map");
        });

        btnendpitexisting.setOnClickListener(v -> {
            trenchSection.setVisibility(View.GONE);
            bottomBarPITEntry.setVisibility(View.VISIBLE);
            entrypitid.setText("Select your existing End Pit entity marker from the map");
        });



        btnCreateTrench.setOnClickListener(v -> {

            if (trenchSection.getVisibility() == View.GONE) {
                trenchSection.setVisibility(View.VISIBLE);
                bottombar.setVisibility(View.GONE);

            } else {
                trenchSection.setVisibility(View.GONE);
                bottombar.setVisibility(View.VISIBLE);
            }

        });

        btnDepth.setOnClickListener(v -> {
            depthSection.setVisibility(View.VISIBLE);
            bottombar.setVisibility(View.GONE);
        });

        btnToggleDepth.setOnClickListener(v -> {

            if (spinnerEntity.getVisibility() == View.GONE) {
                spinnerEntity.setVisibility(View.VISIBLE);
                btnToggleDepth.setImageResource(R.drawable.ic_arrow_down_24);
            } else {
                spinnerEntity.setVisibility(View.GONE);
                btnToggleDepth.setImageResource(R.drawable.ic_arrow_up_24);
            }

        });


        layer.setOnClickListener(v -> {
            Intent intent = new Intent(CreateMeasurement.this, NetworkLayerActivity.class);
            intent.putExtra("type", "measurement");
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
