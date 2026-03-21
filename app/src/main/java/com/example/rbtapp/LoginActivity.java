package com.example.rbtapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.rbtapp.generalpref.GeneralSharedPreferences;
import com.example.rbtapp.home.HomePage;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText userText = findViewById(R.id.userText);
        EditText passwordText = findViewById(R.id.passwordText);

        Button loginButton = findViewById(R.id.login_button);

        String userCode = getIntent().getStringExtra("userCode");
        String password = getIntent().getStringExtra("password");

        if (userCode != null) userText.setText(userCode);
        if (password != null) passwordText.setText(password);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                showLoading("Logging");
                String usercode = userText.getText().toString().trim();
                String password = passwordText.getText().toString().trim();

//                currently commented for testing
//                if (usercode.isEmpty() || password.isEmpty()) {
//                    Toast.makeText(LoginActivity.this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
//                    hideLoading();
//                    return; // Stop execution if fields are empty
//                }else
//                {
                    String status = GeneralSharedPreferences
                        .getInstance(getApplicationContext())
                        .getString("status");
                    Intent intent = new Intent(LoginActivity.this, HomePage.class);
                    intent.putExtra("status", status);
                    startActivity(intent);

                    finish();
//                }

            }
        });
    }
}
