package com.example.rbtapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class LogicalViewFragment extends Fragment {

    private Spinner spinnerEntity;
    private EditText etSearch;
    private ImageView imgScan;
    private Button btnNext;

    public LogicalViewFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_logical_view, container, false);

        // Initialize views
        spinnerEntity = view.findViewById(R.id.spinnerEntity);
        etSearch = view.findViewById(R.id.etSearch);
        imgScan = view.findViewById(R.id.imgScan);
        btnNext = view.findViewById(R.id.btnNext);

        setupSpinner();
        clickListeners();

        return view;
    }

    private void setupSpinner() {
        String[] items = {"Select an entity", "Entity 1", "Entity 2", "Entity 3"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                items
        );

        spinnerEntity.setAdapter(adapter);
    }

    private void clickListeners() {

        imgScan.setOnClickListener(v -> {
            IntentIntegrator integrator = IntentIntegrator.forSupportFragment(LogicalViewFragment.this);
            integrator.setPrompt("Scan a barcode");
            integrator.setBeepEnabled(true);
            integrator.setOrientationLocked(true);
            integrator.initiateScan();
        });

        btnNext.setOnClickListener(v -> {
            String selected = spinnerEntity.getSelectedItem().toString();
            String searchText = etSearch.getText().toString().trim();

            if (selected.equals("Select an entity")) {
                Toast.makeText(getContext(), "Please select an entity", Toast.LENGTH_SHORT).show();
                return;
            }

            if (searchText.isEmpty()) {
                Toast.makeText(getContext(), "Enter search text", Toast.LENGTH_SHORT).show();
                return;
            }

            // Action on NEXT click
            Toast.makeText(getContext(),
                    "Entity: " + selected + "\nSearch: " + searchText,
                    Toast.LENGTH_LONG).show();
        });
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);

        if (result != null) {
            if (result.getContents() != null) {
                // Set scanned value in EditText
                etSearch.setText(result.getContents());
            } else {
                Toast.makeText(getContext(), "Scan Cancelled", Toast.LENGTH_SHORT).show();
            }
        }
    }
}