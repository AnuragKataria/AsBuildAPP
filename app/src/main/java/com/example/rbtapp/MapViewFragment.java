package com.example.rbtapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.tasks.OnSuccessListener;

public class MapViewFragment extends Fragment {

    private SupportMapFragment mapFragment;
    private GoogleMap mMap;
    DrawerLayout drawerLayout;
    ImageView mylocation,terrain,maptypeclose,fltr,layer,bottomaddBtn;

    public MapViewFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_map_view, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        terrain = view.findViewById(R.id.terrain);
        fltr = view.findViewById(R.id.fltr);
        layer = view.findViewById(R.id.layer);
        bottomaddBtn = view.findViewById(R.id.bottomaddBtn);
        FusedLocationProviderClient fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity());


        // Initialize the map
        // Programmatically attach SupportMapFragment
        mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.mapContainer);

        if (mapFragment == null) {
            mapFragment = SupportMapFragment.newInstance();
            getChildFragmentManager().beginTransaction()
                    .replace(R.id.mapContainer, mapFragment)
                    .commit();
        }

        // Set up the map callback
        mapFragment.getMapAsync(googleMap -> {
            mMap = googleMap;

            if (getContext() != null &&
                    ContextCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION)
                            == PackageManager.PERMISSION_GRANTED) {

                mMap.setMyLocationEnabled(true);
                mMap.getUiSettings().setMyLocationButtonEnabled(false);

            } else {
                requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
            }

            mMap.getUiSettings().setCompassEnabled(true);
        });

        mylocation = view.findViewById(R.id.mylocation);
        mylocation.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {

                fusedLocationClient.getLastLocation()
                        .addOnSuccessListener(requireActivity(), new OnSuccessListener<Location>() {
                            @Override
                            public void onSuccess(Location location) {
                                if (location != null && mMap != null) {
                                    mMap.animateCamera(
                                            com.google.android.gms.maps.CameraUpdateFactory.newLatLngZoom(
                                                    new com.google.android.gms.maps.model.LatLng(location.getLatitude(), location.getLongitude()), 15f));
                                } else {
                                    Toast.makeText(getContext(), "Unable to get location", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });

            } else {
                requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
            }
        });

        bottomaddBtn.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());

            LayoutInflater inflater = getLayoutInflater();
            View view2 = inflater.inflate(R.layout.dialog_select_entity, null);

            RadioGroup entityGroup = view2.findViewById(R.id.radioGroupEntity);
            RadioGroup landbaseGroup = view2.findViewById(R.id.radioGroupLandbase);

            builder.setView(view2);

            builder.setPositiveButton("Select", (dialog, which) -> {
                int selectedEntityId = entityGroup.getCheckedRadioButtonId();
                int selectedLandbaseId = landbaseGroup.getCheckedRadioButtonId();

                RadioButton selectedEntity = view2.findViewById(selectedEntityId);
                RadioButton selectedLandbase = view2.findViewById(selectedLandbaseId);

                String entity = selectedEntity != null ? selectedEntity.getText().toString() : "None";
                String landbase = selectedLandbase != null ? selectedLandbase.getText().toString() : "None";

            });

            builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

            builder.create().show();

        });


        layer.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), NetworkLayerActivity.class);
            intent.putExtra("type", "network");
            startActivity(intent);
        });

        fltr.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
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
                    new com.google.android.material.bottomsheet.BottomSheetDialog(getContext());

            View view1 = getLayoutInflater().inflate(R.layout.map_type, null);
            dialog.setContentView(view1);

            // ✅ CLOSE BUTTON
            maptypeclose = view1.findViewById(R.id.maptypeclose);
            maptypeclose.setOnClickListener(v1 -> dialog.dismiss());

            // Map Types
            view1.findViewById(R.id.typeDefault).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
                dialog.dismiss();
            });

            view1.findViewById(R.id.typeSatellite).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
                dialog.dismiss();
            });

            view1.findViewById(R.id.typeHybrid).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
                dialog.dismiss();
            });

            view1.findViewById(R.id.typeTerrain).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
                dialog.dismiss();
            });

            view1.findViewById(R.id.typeNone).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
                dialog.dismiss();
            });

            view1.findViewById(R.id.typeTraffic).setOnClickListener(v1 -> {
                boolean enabled = mMap.isTrafficEnabled();
                mMap.setTrafficEnabled(!enabled);
            });

            dialog.show();
        });

    }
}