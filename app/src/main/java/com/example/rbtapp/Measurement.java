package com.example.rbtapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

public class Measurement extends BaseActivity{

    DrawerLayout drawerLayout;
    Toolbar toolbar;
    ImageView closeBtn;
    Button startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_measurement);

        toolbar = findViewById(R.id.toolbar);
        closeBtn = findViewById(R.id.closeDrawer);
        setSupportActionBar(toolbar);
        drawerLayout = findViewById(R.id.drawerLayout);
        startBtn = findViewById(R.id.startBtn);
        getSupportActionBar().setTitle("Measurement");
        setupDrawer();

        closeBtn.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
        });

        startBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Measurement.this, CreateMeasurement.class);
            startActivity(intent);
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

    }

}
