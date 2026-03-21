package com.example.rbtapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.tasks.OnSuccessListener;


public class offlineMapViewFragment extends Fragment {

    private SupportMapFragment mapFragment;
    private GoogleMap mMap;
    ImageView mylocation,terrain,maptypeclose,fltr,layer,bottomaddBtn;

    public offlineMapViewFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_offline_map_view, container, false);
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
            if (getActivity() instanceof BaseActivity) {
                ((BaseActivity) getActivity()).showAlert(
                        "Info",
                        "Network not downloaded. Please download from More Button!",
                        "OK",
                        null
                );
            }

        });


        layer.setOnClickListener(v -> {
            if (getActivity() instanceof BaseActivity) {
                ((BaseActivity) getActivity()).showAlert(
                        "Info",
                        "Network not downloaded. Please download from More Button!",
                        "OK",
                        null
                );
            }
        });

        fltr.setOnClickListener(v -> {
            if (getActivity() instanceof BaseActivity) {
                ((BaseActivity) getActivity()).showAlert(
                        "Info",
                        "Network not downloaded. Please download from More Button!",
                        "OK",
                        null
                );
            }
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

            view1.findViewById(R.id.typeNone).setOnClickListener(v1 -> {
                mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
                dialog.dismiss();
            });


            dialog.show();
        });
    }
}