package com.example.listcity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> cities = new ArrayList<>();
    ArrayAdapter<String> adapter;
    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);
        EditText editText = findViewById(R.id.editTextCity);
        Button addButton = findViewById(R.id.buttonAdd);
        Button deleteButton = findViewById(R.id.buttonDelete);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cities);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
        });

        addButton.setOnClickListener(v -> {
            String city = editText.getText().toString();

            if (!city.isEmpty()) {
                cities.add(city);
                adapter.notifyDataSetChanged();
                editText.setText("");
            }
        });

        deleteButton.setOnClickListener(v -> {
            if (selectedIndex != -1) {
                cities.remove(selectedIndex);
                adapter.notifyDataSetChanged();
                selectedIndex = -1;
            }
        });
    }
}