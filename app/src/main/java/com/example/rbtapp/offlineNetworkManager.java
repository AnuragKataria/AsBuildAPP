package com.example.rbtapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;

public class offlineNetworkManager extends BaseActivity{

    DrawerLayout drawerLayout;
    Toolbar toolbar;
    BottomNavigationView bottomNav;
    ImageView closeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offline_network_manager);

        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.drawerLayout);
        bottomNav = findViewById(R.id.bottomNav);
        closeBtn = findViewById(R.id.closeDrawer);
        setSupportActionBar(toolbar);
        setupDrawer();

        closeBtn.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
        });

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.mapview) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new offlineMapViewFragment())
                        .commit();
                return true;
            }else if (id == R.id.search) {
                showSearchBottomSheet();
                return true;
            } else if (id == R.id.history) {
                startActivity(new Intent(this, HistoryView.class));
                return true;
            } else if (id == R.id.more) {
                startActivity(new Intent(this, OfflineFeature.class));
                return true;
            }

            return false;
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
                    .replace(R.id.fragmentContainer, new offlineMapViewFragment())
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
