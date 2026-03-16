package com.example.rbtapp;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;


import com.example.rbtapp.model.TnctProject;

import java.util.List;

public class SurveyAdapter extends ArrayAdapter<TnctProject> {

    private final String token;
    private final String userID;
    private OnStatusChangeListener statusChangeListener;

    public interface OnStatusChangeListener {
        void onStatusChanged();
    }

    public void setOnStatusChangeListener(OnStatusChangeListener listener) {
        this.statusChangeListener = listener;
    }


    public SurveyAdapter(Context context, List<TnctProject> data, String token, String userid) {
        super(context, 0, data);
        this.token = token;
        this.userID = userid;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_survey, parent, false);
        }

        TnctProject project = getItem(position);

        if (project != null) {
            TextView tvProject = convertView.findViewById(R.id.tvProject);
            TextView tvState = convertView.findViewById(R.id.tvState);
            TextView tvDistrict = convertView.findViewById(R.id.tvDistrict);
            TextView tvBlock = convertView.findViewById(R.id.tvBlock);
            TextView cardStatus = convertView.findViewById(R.id.cardStatus);
            TextView tvStatus = convertView.findViewById(R.id.tvStatus);
            Button btnAccept = convertView.findViewById(R.id.btnAccept);
            Button btnReject = convertView.findViewById(R.id.btnReject);
            Button btnStartTrip = convertView.findViewById(R.id.btnStartTrip);
            LinearLayout llButtons = convertView.findViewById(R.id.llButtons);

            tvProject.setText("Project : " + project.getTnct_project_name());
            tvState.setText("State : " + project.getTnct_state_name());
            tvDistrict.setText("District : " + project.getTnct_district_name());
            tvBlock.setText("Block : " + project.getTnct_block_name());
            cardStatus.setText("Status : " + project.getStatus());

            if(project.getStatus().equals("Assigned")){
                llButtons.setVisibility(View.VISIBLE);
                btnAccept.setVisibility(View.VISIBLE);
                btnReject.setVisibility(View.VISIBLE);
                btnStartTrip.setVisibility(View.GONE);
                tvStatus.setVisibility(View.GONE);
            }else if(project.getStatus().equals("Accepted")){
                llButtons.setVisibility(View.VISIBLE);
                btnAccept.setVisibility(View.GONE);
                btnReject.setVisibility(View.VISIBLE);
                btnStartTrip.setVisibility(View.VISIBLE);
                tvStatus.setVisibility(View.GONE);
            }else{
                llButtons.setVisibility(View.GONE);
                tvStatus.setVisibility(View.VISIBLE);
            }

            btnReject.setOnClickListener(v -> {

                EditText input = new EditText(getContext());
                input.setHint("Enter rejection reason");
                LinearLayout container = new LinearLayout(getContext());
                container.setOrientation(LinearLayout.VERTICAL);

                int padding = (int) (20 * getContext().getResources().getDisplayMetrics().density); // 20dp
                container.setPadding(padding, padding, padding, padding);

                container.addView(input);

                new AlertDialog.Builder(getContext())
                        .setTitle("Confirm Rejection")
                        .setView(container)
                        .setPositiveButton("Submit", (dialog, which) -> {

                            String remark = input.getText().toString().trim();

                            if (remark.isEmpty()) {
                                Toast.makeText(getContext(), "Please enter a rejection reason", Toast.LENGTH_SHORT).show();
                                return;
                            }else
                            {
                                Toast.makeText(getContext(), "Block Rejected", Toast.LENGTH_SHORT).show();
                                if (statusChangeListener != null) {
                                    statusChangeListener.onStatusChanged();
                                }
                            }

                            llButtons.setVisibility(View.GONE);
                            tvStatus.setVisibility(View.VISIBLE);
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            });

            btnAccept.setOnClickListener(v -> {
                new AlertDialog.Builder(getContext())
                        .setTitle("Confirm Acceptance")
                        .setMessage("Are you sure you want to accept this route?")
                        .setPositiveButton("Yes", (dialog, which) -> {

                            Toast.makeText(getContext(), "Block Accepted", Toast.LENGTH_SHORT).show();
                            if (statusChangeListener != null) {
                                statusChangeListener.onStatusChanged();
                            }

                            btnAccept.setVisibility(View.GONE);
                            btnReject.setVisibility(View.VISIBLE);
                            btnStartTrip.setVisibility(View.VISIBLE);
                        })
                        .setNegativeButton("No", null)
                        .show();
            });


            btnStartTrip.setOnClickListener(v -> {
                Intent intent = new Intent(getContext(), MapActivity.class);

                // If starting from Adapter, need to add this flag
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                intent.putExtra("state_code", project.getTnct_state_code());
                intent.putExtra("dist_code", project.getTnct_district_code());
                intent.putExtra("block_code", project.getTnct_block_code());

                // Start Activity
                getContext().startActivity(intent);
            });
        }

        return convertView;
    }
}

