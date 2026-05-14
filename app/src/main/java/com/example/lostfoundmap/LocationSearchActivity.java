package com.example.lostfoundmap;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONArray;
import org.json.JSONObject;
import java.net.URLEncoder;
import java.util.ArrayList;
import okhttp3.*;

public class LocationSearchActivity extends AppCompatActivity {

    private EditText edtSearch;
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private final ArrayList<String> locationNames = new ArrayList<>();
    private final ArrayList<Double> latitudes = new ArrayList<>();
    private final ArrayList<Double> longitudes = new ArrayList<>();
    private final OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location_search);

        edtSearch = findViewById(R.id.edtSearchLocation);
        Button btnSearch = findViewById(R.id.btnSearchLocation);
        listView = findViewById(R.id.listLocations);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, locationNames);
        listView.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> searchLocation());

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent result = new Intent();
            result.putExtra("locationName", locationNames.get(position));
            result.putExtra("latitude", latitudes.get(position));
            result.putExtra("longitude", longitudes.get(position));
            setResult(RESULT_OK, result);
            finish();
        });
    }

    private void searchLocation() {
        String query = edtSearch.getText().toString().trim();

        if (query.isEmpty()) {
            Toast.makeText(this, "Enter a location", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String encodedQuery = URLEncoder.encode(query, "UTF-8");
            String url = "https://nominatim.openstreetmap.org/search?q=" + encodedQuery + "&format=json&limit=5";

            Request request = new Request.Builder()
                    .url(url)
                    .header("User-Agent", "LostFoundMapApp")
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, java.io.IOException e) {
                    runOnUiThread(() -> Toast.makeText(LocationSearchActivity.this, "Location search failed", Toast.LENGTH_SHORT).show());
                }

                @Override
                public void onResponse(Call call, Response response) throws java.io.IOException {
                    String body = response.body().string();

                    runOnUiThread(() -> {
                        try {
                            locationNames.clear();
                            latitudes.clear();
                            longitudes.clear();

                            JSONArray array = new JSONArray(body);

                            for (int i = 0; i < array.length(); i++) {
                                JSONObject obj = array.getJSONObject(i);
                                locationNames.add(obj.getString("display_name"));
                                latitudes.add(obj.getDouble("lat"));
                                longitudes.add(obj.getDouble("lon"));
                            }

                            adapter.notifyDataSetChanged();

                            if (array.length() == 0) {
                                Toast.makeText(LocationSearchActivity.this, "No locations found", Toast.LENGTH_SHORT).show();
                            }

                        } catch (Exception e) {
                            Toast.makeText(LocationSearchActivity.this, "Could not read search results", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            });

        } catch (Exception e) {
            Toast.makeText(this, "Search error", Toast.LENGTH_SHORT).show();
        }
    }
}