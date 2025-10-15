//package com.example.samridhi;
//
//import android.os.Bundle;
//import android.util.Log;
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//import com.android.volley.Request;
//import com.android.volley.RequestQueue;
//import com.android.volley.toolbox.StringRequest;
//import com.android.volley.toolbox.Volley;
//import org.json.JSONArray;
//import org.json.JSONException;
//import org.json.JSONObject;
//import java.util.ArrayList;
//
//
//public class Main_Activity extends AppCompatActivity {
//    RecyclerView recyclerView;
//    RecyclerViewAdapter adapter;
//    RecyclerView.LayoutManager layoutManager;
//
//    @Override
//    protected void onCreate(@Nullable Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.recyclesql);
//
//        recyclerView = findViewById(R.id.recyclerView);
//        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        adapter = new RecyclerViewAdapter(this, new ArrayList<>());
//        recyclerView.setAdapter(adapter);
//
//        sqlDisplay();
//    }
//
//    private void sqlDisplay() {
//        RequestQueue requestQueue = Volley.newRequestQueue(this);
//        String url = "http://192.168.208.204/test/getData.php";
//
//        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
//                response -> {
//                    Log.d("Response", response);
//                    ResponseDisplay(response);
//                },
//                error -> Log.d("Volley Error", error.toString()));
//
//        requestQueue.add(stringRequest);
//    }
//
//    private void ResponseDisplay(String response) {
//        try {
//            ArrayList<dataModel> dataList = new ArrayList<>();
//            JSONObject jsonObject = new JSONObject(response);
//            JSONArray array = jsonObject.getJSONArray("Data");
//
//            for (int i = 0; i < array.length(); i++) {
//                JSONObject obj = array.getJSONObject(i);
//                int id = obj.getInt("sid");
//                String name = obj.getString("name");
//                String address = obj.getString("address");
//
//                dataList.add(new dataModel(id, name, address));
//            }
//            layoutManager = new LinearLayoutManager(this);
//            recyclerView.setLayoutManager(layoutManager);
//            adapter = new RecyclerViewAdapter(Main_Activity.this, dataList);
//            recyclerView.setAdapter(adapter);
//
//        } catch (JSONException e) {
//            Log.d("JSON Error", e.toString());
//        }
//    }
//}
