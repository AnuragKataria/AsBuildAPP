package com.example.rbtapp;

import android.content.Intent;
import android.os.Bundle;

public class offlineNetworkTicketActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offline_network_ticket);

        showAlert("Info", "Please Download network tickets", "OK", () -> {
            startActivity(new Intent(this, OfflineFeature.class));
        });
    }
}
