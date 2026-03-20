package com.example.rbtapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;

public class NetworkManager extends BaseActivity{

    DrawerLayout drawerLayout;
    Toolbar toolbar;
    BottomNavigationView bottomNav;
    ImageView closeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_network_manager);

        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.drawerLayout);
        bottomNav = findViewById(R.id.bottomNav);
        closeBtn = findViewById(R.id.closeDrawer);
        setSupportActionBar(toolbar);
        setupDrawer();

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.mapview) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new MapViewFragment())
                        .commit();
                return true;
            }else if (id == R.id.search) {
                showSearchBottomSheet();
                return true;
            } else if (id == R.id.logicalview) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new LogicalViewFragment())
                        .commit();
                return true;
            } else if (id == R.id.more) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new MoreFragment())
                        .commit();
                return true;
            }

            return false;
        });

        closeBtn.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
        });

        ActionBarDrawerToggle toggle =
                new ActionBarDrawerToggle(
                        this,
                        drawerLayout,
                        toolbar,
                        R.string.open,
                        R.string.close);

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();


        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, new MapViewFragment())
                    .commit();
        }
    }

    private void showSearchBottomSheet() {

        View view = getLayoutInflater().inflate(R.layout.networkmanager_bottom_split_options, null);
        BottomSheetDialog dialog = new BottomSheetDialog(this);
        dialog.setContentView(view);
        dialog.show();

        view.findViewById(R.id.searchloc).setOnClickListener(v1 -> {
            dialog.dismiss();
        });

        view.findViewById(R.id.searchentity).setOnClickListener(v2 -> {
            dialog.dismiss();
        });

        view.findViewById(R.id.bottomsplitclose).setOnClickListener(v2 -> {
            dialog.dismiss();
        });

    }
}
