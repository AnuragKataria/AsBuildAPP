package com.example.rbtapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.example.rbtapp.generalpref.GeneralSharedPreferences;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(this::checkLoginState, 1500);
    }

    private void checkLoginState() {
        goToLogin(false);
    }


    private void goToLogin(boolean prefill) {
        Intent i = new Intent(this, LoginActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        if (prefill) {
            // send saved username & password to LoginActivity
            String userCode = GeneralSharedPreferences.getInstance(this).getString("UserCode");
            String password = GeneralSharedPreferences.getInstance(this).getString("Password");
            i.putExtra("userCode", userCode);
            i.putExtra("password", password);
        }

        startActivity(i);
        finish();
    }
}