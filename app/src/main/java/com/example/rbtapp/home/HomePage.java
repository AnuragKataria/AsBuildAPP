package com.example.rbtapp.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rbtapp.BaseActivity;
import com.example.rbtapp.LoginActivity;
import com.example.rbtapp.R;
import com.example.rbtapp.UploadActivity;
import com.example.rbtapp.model.Module;
import com.example.rbtapp.model.ModuleAdapter;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends BaseActivity {

    DrawerLayout drawerLayout;
    LinearLayout logout;
    Toolbar toolbar;
    RecyclerView recyclerView;
    ImageView closeBtn,uploadBtn;
    String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        status = getIntent().getStringExtra("status");
        uploadBtn = findViewById(R.id.uploadBtn);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        logout = findViewById(R.id.menuLogout);
        drawerLayout = findViewById(R.id.drawerLayout);
        closeBtn = findViewById(R.id.closeDrawer);
        recyclerView = findViewById(R.id.moduleRecycler);
        getSupportActionBar().setTitle("Network Access");
        setupDrawer();

        List<Module> list = new ArrayList<>();


        uploadBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomePage.this, UploadActivity.class);
            startActivity(intent);
        });

        closeBtn.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
        });

        logout.setOnClickListener(v -> {

            Intent intent = new Intent(HomePage.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

        });

        ActionBarDrawerToggle toggle =
                new ActionBarDrawerToggle(
                        this,drawerLayout,toolbar,
                        R.string.open,
                        R.string.close);

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        if ("online".equals(status)) {
            list.add(new Module("Network Tickets", "for network tickets"));
            list.add(new Module("Measurement", "for measurement"));
            list.add(new Module("Cable Blowing", "Cable Blowing"));
            list.add(new Module("Network Manager", "For network manager"));
        }else{
            list.add(new Module("Network Tickets", "for network tickets"));
            list.add(new Module("Network Manager", "For network manager"));
        }

        ModuleAdapter adapter = new ModuleAdapter(this,list,status);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}
