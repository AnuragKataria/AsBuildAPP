package com.example.rbtapp;

// BaseActivity.java
import android.app.ProgressDialog;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

public abstract class BaseActivity extends AppCompatActivity {

    private ProgressDialog progressDialog;

    /**
     * Shows the loading dialog with a custom message.
     * Must be called on the Main (UI) thread.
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
