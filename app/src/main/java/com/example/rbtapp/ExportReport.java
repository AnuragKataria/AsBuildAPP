package com.example.rbtapp;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.widget.Toolbar;

import java.util.Calendar;

public class ExportReport extends BaseActivity {

    Toolbar toolbar;
    EditText fromDate,toDate;
    Spinner spinnerRegion,spinnerProvince,spinnerNetworkStatus,spinnerPresentUser,spinnerUser,spinnerEntity,spinnerThirdPrtyVen,spinnerProjectCode,spinnerPlanningCode,spinnerWorkOrder,spinnerPurposeCode,spinnerDurationBased,spinnerDuration;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_export_report);

        toolbar = findViewById(R.id.toolbar);
        spinnerRegion = findViewById(R.id.spinnerRegion);
        spinnerProvince = findViewById(R.id.spinnerProvince);
        spinnerNetworkStatus = findViewById(R.id.spinnerNetworkStatus);
        spinnerPresentUser = findViewById(R.id.spinnerPresentUser);
        spinnerUser = findViewById(R.id.spinnerUser);
        spinnerEntity = findViewById(R.id.spinnerEntity);
        spinnerThirdPrtyVen = findViewById(R.id.spinnerThirdPrtyVen);
        spinnerProjectCode = findViewById(R.id.spinnerProjectCode);
        spinnerPlanningCode = findViewById(R.id.spinnerPlanningCode);
        spinnerWorkOrder = findViewById(R.id.spinnerWorkOrder);
        spinnerPurposeCode = findViewById(R.id.spinnerPurposeCode);
        spinnerDurationBased = findViewById(R.id.spinnerDurationBased);
        spinnerDuration = findViewById(R.id.spinnerDuration);
        fromDate = findViewById(R.id.fromDate);
        toDate = findViewById(R.id.toDate);
        setSupportActionBar(toolbar);

        // Example data for all spinners (replace with your actual data)
        String[] regions = {"--All--", "North", "South", "East", "West"};
        String[] provinces = {"--All--", "Province 1", "Province 2"};
        String[] networkStatuses = {"--All--", "Online", "Offline"};
        String[] presentUsers = {"1 Selected", "User A", "User B"};
        String[] users = {"4 Selected", "User A", "User B", "User C", "User D"};
        String[] entities = {"--All--", "Entity 1", "Entity 2"};
        String[] thirdPartyVendors = {"--All--", "Vendor 1", "Vendor 2"};
        String[] projectCodes = {"--All--", "Project X", "Project Y"};
        String[] planningCodes = {"--All--", "Plan A", "Plan B"};
        String[] workOrders = {"--All--", "Order 1", "Order 2"};
        String[] purposeCodes = {"--All--", "Purpose 1", "Purpose 2"};
        String[] durationBasedOn = {"--All--", "Start Date", "End Date"};
        String[] durations = {"--All--", "1 Day", "1 Week", "1 Month"};

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        setupSpinner(spinnerRegion, regions);
        setupSpinner(spinnerProvince, provinces);
        setupSpinner(spinnerNetworkStatus, networkStatuses);
        setupSpinner(spinnerPresentUser, presentUsers);
        setupSpinner(spinnerUser, users);
        setupSpinner(spinnerEntity, entities);
        setupSpinner(spinnerThirdPrtyVen, thirdPartyVendors);
        setupSpinner(spinnerProjectCode, projectCodes);
        setupSpinner(spinnerPlanningCode, planningCodes);
        setupSpinner(spinnerWorkOrder, workOrders);
        setupSpinner(spinnerPurposeCode, purposeCodes);
        setupSpinner(spinnerDurationBased, durationBasedOn);
        setupSpinner(spinnerDuration, durations);

        fromDate.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                    (view, year1, monthOfYear, dayOfMonth) -> {
                        String selectedDate = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1;
                        fromDate.setText(selectedDate);
                    }, year, month, day);
            datePickerDialog.show();
        });

        toDate.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                    (view, year1, monthOfYear, dayOfMonth) -> {
                        String selectedDate = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1;
                        toDate.setText(selectedDate);
                    }, year, month, day);
            datePickerDialog.show();
        });


    }

    private void setupSpinner(Spinner spinner, String[] data) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, data);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
