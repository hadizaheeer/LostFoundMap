package com.example.lostfoundmap;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import java.util.ArrayList;

public class MapActivity extends AppCompatActivity {

    private MapView mapView;
    private EditText edtRadius;
    private LostFoundDatabaseHelper dbHelper;
    private double userLat = -37.8136;
    private double userLon = 144.9631;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().setUserAgentValue(getPackageName());
        setContentView(R.layout.activity_map);

        dbHelper = new LostFoundDatabaseHelper(this);
        mapView = findViewById(R.id.mapView);
        edtRadius = findViewById(R.id.edtRadius);
        Button btnApplyRadius = findViewById(R.id.btnApplyRadius);

        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        btnApplyRadius.setOnClickListener(v -> loadMapMarkers());

        getUserLocation();
        loadMapMarkers();
    }

    private void getUserLocation() {
        LocationManager locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 102);
            return;
        }

        Location location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);

        if (location == null) {
            location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
        }

        if (location != null) {
            userLat = location.getLatitude();
            userLon = location.getLongitude();
        }
    }

    private void loadMapMarkers() {
        mapView.getOverlays().clear();

        double radiusKm = 99999;

        String radiusText = edtRadius.getText().toString().trim();
        if (!radiusText.isEmpty()) {
            try {
                radiusKm = Double.parseDouble(radiusText);
            } catch (Exception e) {
                Toast.makeText(this, "Invalid radius", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        GeoPoint userPoint = new GeoPoint(userLat, userLon);
        mapView.getController().setZoom(12.0);
        mapView.getController().setCenter(userPoint);

        Marker userMarker = new Marker(mapView);
        userMarker.setPosition(userPoint);
        userMarker.setTitle("Your Current Location");
        userMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        mapView.getOverlays().add(userMarker);

        ArrayList<LostFoundItem> items = dbHelper.getAllItems();
        int shownCount = 0;

        for (LostFoundItem item : items) {
            double distance = calculateDistanceKm(userLat, userLon, item.latitude, item.longitude);

            if (distance <= radiusKm) {
                GeoPoint point = new GeoPoint(item.latitude, item.longitude);

                Marker marker = new Marker(mapView);
                marker.setPosition(point);
                marker.setTitle(item.postType + ": " + item.name);
                marker.setSnippet(item.category + "\n" + item.locationName + "\n" + String.format("%.2f km away", distance));
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
                mapView.getOverlays().add(marker);

                shownCount++;
            }
        }

        mapView.invalidate();
        Toast.makeText(this, shownCount + " item(s) shown on map", Toast.LENGTH_SHORT).show();
    }

    private double calculateDistanceKm(double lat1, double lon1, double lat2, double lon2) {
        double earthRadius = 6371;

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2)
                * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return earthRadius * c;
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mapView.onPause();
    }
}