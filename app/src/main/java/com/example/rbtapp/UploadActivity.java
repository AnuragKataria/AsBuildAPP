package com.example.rbtapp;

import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;

public class UploadActivity extends BaseActivity {

    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Saved Videos");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Upload");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Back button
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Close this page
        return true;
    }
}