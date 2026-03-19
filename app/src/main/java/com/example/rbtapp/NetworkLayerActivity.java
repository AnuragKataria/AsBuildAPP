package com.example.rbtapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class NetworkLayerActivity extends AppCompatActivity {

    TextView pBox,aBox,dBox,lBox;
    Button btnCancel,btnApply;
    String type;
    LinearLayout listmeasurementContainer,listcableContainer,listnetworkContainer,containerFilters;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_network_layer);

        type = getIntent().getStringExtra("type");
        pBox = findViewById(R.id.pBox);
        aBox = findViewById(R.id.aBox);
        dBox = findViewById(R.id.dBox);
        lBox = findViewById(R.id.lBox);
        btnCancel = findViewById(R.id.btnCancel);
        btnApply = findViewById(R.id.btnApply);
        listcableContainer = findViewById(R.id.listcableContainer);
        listmeasurementContainer = findViewById(R.id.listmeasurementContainer);
        listnetworkContainer = findViewById(R.id.listnetworkContainer);
        containerFilters = findViewById(R.id.containerFilters);

        if ("cable".equals(type)) {
            listcableContainer.setVisibility(View.VISIBLE);
        } else if ("measurement".equals(type)) {
            listmeasurementContainer.setVisibility(View.VISIBLE);
        }else if ("network".equals(type)){
            listnetworkContainer.setVisibility(View.VISIBLE);
            containerFilters.setVisibility(View.GONE);
        }

        btnApply.setOnClickListener(v -> {
            // Close screen
            finish();
        });

        btnCancel.setOnClickListener(v -> {
            // Close screen
            finish();
        });

        View.OnClickListener toggleListener = v -> {
            v.setSelected(!v.isSelected());
        };

        pBox.setOnClickListener(toggleListener);
        aBox.setOnClickListener(toggleListener);
        dBox.setOnClickListener(toggleListener);
        lBox.setOnClickListener(toggleListener);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Layers");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // back button
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}