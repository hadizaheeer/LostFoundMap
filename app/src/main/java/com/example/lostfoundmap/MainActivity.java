package com.example.lostfoundmap;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private LostFoundDatabaseHelper dbHelper;
    private RecyclerView recyclerView;
    private LostFoundAdapter adapter;
    private ArrayList<LostFoundItem> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new LostFoundDatabaseHelper(this);

        Button btnAdd = findViewById(R.id.btnAddAdvert);
        Button btnMap = findViewById(R.id.btnShowMap);
        recyclerView = findViewById(R.id.recyclerViewItems);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnAdd.setOnClickListener(v -> startActivity(new Intent(this, AddItemActivity.class)));
        btnMap.setOnClickListener(v -> startActivity(new Intent(this, MapActivity.class)));

        loadItems();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadItems();
    }

    private void loadItems() {
        itemList = dbHelper.getAllItems();
        adapter = new LostFoundAdapter(itemList, item -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("id", item.id);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }
}