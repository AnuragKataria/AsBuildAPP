package com.example.rbtapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MoreFragment extends Fragment {

    LinearLayout itemConnection, itemExport;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_more, container, false);

        itemConnection = view.findViewById(R.id.itemConnection);
        itemExport = view.findViewById(R.id.itemExport);

        itemConnection.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ConnectionPathActivity.class);
            startActivity(intent);
        });

        itemExport.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ExportReport.class);
            startActivity(intent);
        });

        return view;
    }
}