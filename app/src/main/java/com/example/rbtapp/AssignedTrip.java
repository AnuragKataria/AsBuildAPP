package com.example.rbtapp;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.rbtapp.generalpref.GeneralSharedPreferences;
import com.example.rbtapp.model.TnctProject;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AssignedTrip extends BaseActivity {

    List<TnctProject> projectList = new ArrayList<>();
    public int stateCode=0, districtCode=0, blockCode = 0;
    public String blockName = "";
//    Spinner spinnerBlocks;
    TextView tvEmpty;
    ListView listView;
    SwipeRefreshLayout swipeRefresh;
    String token="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assigned_trip);
//        spinnerBlocks = findViewById(R.id.spinnerBlock);
        tvEmpty = findViewById(R.id.tvEmpty);
        listView = findViewById(R.id.listTrips);
        swipeRefresh = findViewById(R.id.swipeRefresh);

//        token = (String) GeneralSharedPreferences.getInstance(this).getString("AuthToken");
//        TokenAuth.getInstance().startApiLoop(this,token);


// Dummy Record 1 - Assigned
        TnctProject p1 = new TnctProject();
        p1.setTnct_project_id("1");
        p1.setTnct_project_name("Road Survey Project");
        p1.setTnct_state_code("MH");
        p1.setTnct_state_name("Maharashtra");
        p1.setTnct_district_code("PUN");
        p1.setTnct_district_name("Pune");
        p1.setTnct_block_code("B01");
        p1.setTnct_block_name("Shivajinagar");
        p1.setStatus("Assigned");

        projectList.add(p1);


// Dummy Record 2 - Accepted
        TnctProject p2 = new TnctProject();
        p2.setTnct_project_id("2");
        p2.setTnct_project_name("Water Survey Project");
        p2.setTnct_state_code("MH");
        p2.setTnct_state_name("Maharashtra");
        p2.setTnct_district_code("MUM");
        p2.setTnct_district_name("Mumbai");
        p2.setTnct_block_code("B02");
        p2.setTnct_block_name("Andheri");
        p2.setStatus("Accepted");

        projectList.add(p2);


// Dummy Record 3 - Completed
        TnctProject p3 = new TnctProject();
        p3.setTnct_project_id("3");
        p3.setTnct_project_name("Electric Survey Project");
        p3.setTnct_state_code("MH");
        p3.setTnct_state_name("Maharashtra");
        p3.setTnct_district_code("NGP");
        p3.setTnct_district_name("Nagpur");
        p3.setTnct_block_code("B03");
        p3.setTnct_block_name("Sitabuldi");
        p3.setStatus("Rejected");

        projectList.add(p3);


        showLoading("Fetching Assigned Routes");
        fetchAssignedData();

        swipeRefresh.setOnRefreshListener(() -> {

            showLoading("Fetching Assigned Routes");
            fetchAssignedData();
            // Stop the refresh animation once data is loaded
            swipeRefresh.setRefreshing(false);
        });


    }

    private void fetchAssignedData() {

        hideLoading();
        SurveyAdapter adapter = new SurveyAdapter(AssignedTrip.this, projectList,"token","userID");
        adapter.setOnStatusChangeListener(() -> {
            showLoading("Loading Data");
            fetchAssignedData();
        });
        listView.setAdapter(adapter);
        listView.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);
    }
}
