package com.example.lostfoundmap;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private LostFoundDatabaseHelper dbHelper;
    private int itemId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        dbHelper = new LostFoundDatabaseHelper(this);
        itemId = getIntent().getIntExtra("id", -1);

        TextView txtDetails = findViewById(R.id.txtDetails);
        Button btnRemove = findViewById(R.id.btnRemove);

        LostFoundItem item = dbHelper.getItemById(itemId);

        if (item != null) {
            String details =
                    "Type: " + item.postType +
                            "\nName: " + item.name +
                            "\nPhone: " + item.phone +
                            "\nCategory: " + item.category +
                            "\nDescription: " + item.description +
                            "\nDate: " + item.date +
                            "\nLocation: " + item.locationName +
                            "\nLatitude: " + item.latitude +
                            "\nLongitude: " + item.longitude +
                            "\nPosted: " + item.timestamp;

            txtDetails.setText(details);
        }

        btnRemove.setOnClickListener(v -> {
            dbHelper.deleteItem(itemId);
            Toast.makeText(this, "Advert removed", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}