package com.example.rbtapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ConnectionPathActivity extends BaseActivity {

    Spinner spinnerEntity, spinnerCore;
    EditText etSearch;
    ImageView imgScan;
    Button btnShowRoute;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_connection_path);

        toolbar = findViewById(R.id.toolbar);
        spinnerEntity = findViewById(R.id.spinnerEntity);
        spinnerCore = findViewById(R.id.spinnerCore);
        etSearch = findViewById(R.id.etSearch);
        imgScan = findViewById(R.id.imgScan);
        btnShowRoute = findViewById(R.id.btnShowRoute);
        setSupportActionBar(toolbar);
        setupSpinners();

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

    }

    private void setupSpinners() {
        String[] entityList = {"Select an entity", "Entity 1", "Entity 2"};
        String[] coreList = {"Select Core/Port", "Core 1", "Core 2"};

        ArrayAdapter<String> adapter1 = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                entityList
        );

        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                coreList
        );

        spinnerEntity.setAdapter(adapter1);
        spinnerCore.setAdapter(adapter2);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
