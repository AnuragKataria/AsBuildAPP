package com.example.rbtapp;

// BaseActivity.java

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.rbtapp.generalpref.GeneralSharedPreferences;
import com.example.rbtapp.home.HomePage;

public abstract class BaseActivity extends AppCompatActivity {

    private ProgressDialog progressDialog;
    protected DrawerLayout drawerLayout;
    LinearLayout menuHome, menuAppInfo, logout;
    ImageView closeBtn;
    CheckBox offlineCheck;

    protected void setupDrawer() {
        drawerLayout = findViewById(R.id.drawerLayout);

        menuHome = findViewById(R.id.menuHome);
        menuAppInfo = findViewById(R.id.menuAppInfo);
        logout = findViewById(R.id.menuLogout);
        closeBtn = findViewById(R.id.closeDrawer);
        offlineCheck = findViewById(R.id.offlineCheck);

        menuHome.setOnClickListener(v -> {
            drawerLayout.closeDrawer(GravityCompat.START);
            Intent intent = new Intent(this, HomePage.class);
            intent.putExtra("status", "online");
            startActivity(intent);
            finish();
        });

        menuAppInfo.setOnClickListener(v -> {
            drawerLayout.closeDrawer(GravityCompat.START);
            startActivity(new Intent(this, AppInfoActivity.class));
        });

        logout.setOnClickListener(v -> {
            drawerLayout.closeDrawer(GravityCompat.START);

            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        closeBtn.setOnClickListener(v -> drawerLayout.closeDrawers());

        offlineCheck.setOnClickListener(v -> {

            boolean isChecked = offlineCheck.isChecked();

            GeneralSharedPreferences.getInstance(getApplicationContext()).saveString("status", isChecked ? "offline" : "online");

            Intent intent = new Intent(this, HomePage.class);
            intent.putExtra("status", isChecked ? "offline" : "online");
            startActivity(intent);

        });

        String status = GeneralSharedPreferences
                .getInstance(getApplicationContext())
                .getString("status");

        if ("offline".equals(status)) {
            offlineCheck.setChecked(true);
        } else {
            offlineCheck.setChecked(false);
        }

    }

    public void showAlert(String title, String message, String buttonText, Runnable onClick) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton(buttonText, (dialog, which) -> {
                    dialog.dismiss();
                    if (onClick != null) onClick.run();
                })
                .show();
    }


    /**
     * Shows the loading dialog with a custom message.
     * Must be called on the Main (UI) thread.
     *
     * @param message The text to display in the dialog.
     */
    public void showLoading(String message) {
        if (progressDialog == null) {
            // Use the activity context ('this')
            progressDialog = new ProgressDialog(this);
            progressDialog.setCancelable(false); // Prevent dismissal by tapping outside
            progressDialog.setCanceledOnTouchOutside(false);
        }

        // Always update the message in case it changes
        progressDialog.setMessage(message);

        if (!progressDialog.isShowing()) {
            progressDialog.show();
        }
    }

    /**
     * Shows the loading dialog with a default message.
     * Must be called on the Main (UI) thread.
     */
    public void showLoading() {
        showLoading("Loading..."); // Default message
    }

    /**
     * Hides the loading dialog.
     * Must be called on the Main (UI) thread.
     */
    public void hideLoading() {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Crucial: Dismiss the dialog to prevent window leaks if the activity is destroyed
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }
}
