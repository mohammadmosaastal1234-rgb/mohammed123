package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {
    private final ArrayList<AndroidVersion> androidVersions = new ArrayList<>();
    private AndroidVersionAdapter adapter;
    private boolean sortedAscending = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.androidVersionsRecyclerView);
        Button sortButton = findViewById(R.id.sortButton);

        createAndroidVersionList();

        adapter = new AndroidVersionAdapter(androidVersions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        sortButton.setOnClickListener(v -> {
            if (sortedAscending) {
                createAndroidVersionList();
                sortButton.setText(R.string.sort_alphabetically);
            } else {
                Collections.sort(androidVersions, (v1, v2) -> v1.codeName.compareTo(v2.codeName));
                sortButton.setText(R.string.show_original_order);
            }
            sortedAscending = !sortedAscending;
            adapter.notifyDataSetChanged();
        });
    }

    private void createAndroidVersionList() {
        androidVersions.clear();
        androidVersions.add(new AndroidVersion(R.drawable.logo_donut, "Donut", "1.6"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_eclair, "\u00C9clair", "2.0 - 2.1"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_froyo, "Froyo", "2.2 - 2.2.3"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_gingerbread, "Gingerbread", "2.3 - 2.3.7"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_honeycomb, "Honeycomb", "3.0 - 3.2.6"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_ice_cream_sandwich, "Ice Cream Sandwich", "4.0 - 4.0.4"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_jelly_bean, "Jelly Bean", "4.1 - 4.3.1"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_kitkat, "KitKat", "4.4 - 4.4.4"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_lollipop, "Lollipop", "5.0 - 5.1.1"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_marshmallow, "Marshmallow", "6.0 - 6.0.1"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_nougat, "Nougat", "7.0 - 7.1.2"));
        androidVersions.add(new AndroidVersion(R.drawable.logo_oreo, "Oreo", "8.0 - 8.1"));
    }
}
