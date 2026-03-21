package com.example.rbtapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;

public class AppInfoActivity extends BaseActivity{

    Toolbar toolbar;
    TextView appinfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_info);

        toolbar = findViewById(R.id.toolbar);
        appinfo = findViewById(R.id.appinfo);
        setSupportActionBar(toolbar);

        appinfo.setText("Smart Inventory is a mobile application for providing network solutions. It is designed for mobile workforce and provides an optimized and smart user interface for users to access and update network data from their mobile devices towards developing a planned and efficient notwork solutions.");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }


    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
