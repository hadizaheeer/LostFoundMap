package com.example.lostfoundmap;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class AddItemActivity extends AppCompatActivity {

    private static final int LOCATION_SEARCH_REQUEST = 200;
    private EditText edtName, edtPhone, edtDescription, edtDate, edtLocation;
    private RadioGroup radioGroupType;
    private Spinner spinnerCategory;
    private double selectedLat = 0.0;
    private double selectedLon = 0.0;
    private LostFoundDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        dbHelper = new LostFoundDatabaseHelper(this);

        radioGroupType = findViewById(R.id.radioGroupType);
        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtDescription = findViewById(R.id.edtDescription);
        edtDate = findViewById(R.id.edtDate);
        edtLocation = findViewById(R.id.edtLocation);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        Button btnCurrentLocation = findViewById(R.id.btnCurrentLocation);
        Button btnSave = findViewById(R.id.btnSave);

        String[] categories = {"Electronics", "Clothing", "Keys", "Wallet", "Bag", "Other"};
        spinnerCategory.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories));

        edtLocation.setFocusable(false);
        edtLocation.setOnClickListener(v -> {
            Intent intent = new Intent(this, LocationSearchActivity.class);
            startActivityForResult(intent, LOCATION_SEARCH_REQUEST);
        });

        btnCurrentLocation.setOnClickListener(v -> getCurrentLocation());
        btnSave.setOnClickListener(v -> saveItem());
    }

    private void getCurrentLocation() {
        LocationManager locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 101);
            return;
        }

        Location location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);

        if (location == null) {
            location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
        }

        if (location != null) {
            selectedLat = location.getLatitude();
            selectedLon = location.getLongitude();
            edtLocation.setText("Current Location: " + selectedLat + ", " + selectedLon);
        } else {
            Toast.makeText(this, "Unable to get location. Try opening Maps once or use search.", Toast.LENGTH_LONG).show();
        }
    }

    private void saveItem() {
        int selectedTypeId = radioGroupType.getCheckedRadioButtonId();

        if (selectedTypeId == -1) {
            Toast.makeText(this, "Please select Lost or Found", Toast.LENGTH_SHORT).show();
            return;
        }

        String name = edtName.getText().toString().trim();
        String phone = edtPhone.getText().toString().trim();
        String description = edtDescription.getText().toString().trim();
        String date = edtDate.getText().toString().trim();
        String locationName = edtLocation.getText().toString().trim();
        String category = spinnerCategory.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty() || description.isEmpty() || date.isEmpty() || locationName.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedLat == 0.0 && selectedLon == 0.0) {
            Toast.makeText(this, "Please choose a valid location", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRadio = findViewById(selectedTypeId);
        String postType = selectedRadio.getText().toString();

        dbHelper.insertItem(postType, name, phone, description, date, locationName, selectedLat, selectedLon, category);
        Toast.makeText(this, "Advert saved successfully", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == LOCATION_SEARCH_REQUEST && resultCode == RESULT_OK && data != null) {
            edtLocation.setText(data.getStringExtra("locationName"));
            selectedLat = data.getDoubleExtra("latitude", 0.0);
            selectedLon = data.getDoubleExtra("longitude", 0.0);
        }
    }
}