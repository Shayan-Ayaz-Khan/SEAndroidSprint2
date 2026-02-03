package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    EditText cityEditText;
    LinearLayout inputArea;
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cityList = findViewById(R.id.city_list);
        cityEditText = findViewById(R.id.edit_text_city);
        inputArea = findViewById(R.id.input_area);
        Button addButton = findViewById(R.id.button_add);
        Button deleteButton = findViewById(R.id.button_delete);
        Button confirmButton = findViewById(R.id.button_confirm);


        String[] cities = {"Islamabad", "Lahore", "Karachi", "Peshawar", "Hyderabad", "Quetta"};
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);



        addButton.setOnClickListener(v -> {
            inputArea.setVisibility(View.VISIBLE);
        });

        confirmButton.setOnClickListener(v -> {
            String newCity = cityEditText.getText().toString();

            if (!newCity.isEmpty()) {
                dataList.add(newCity);                  // Add to data list
                cityAdapter.notifyDataSetChanged();     // Refresh the list view!
                cityEditText.setText("");               // Clear the text box
                inputArea.setVisibility(View.GONE);     // Hide the input area
            }
        });

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position; // Store the index of the clicked item
            Toast.makeText(MainActivity.this, "Selected: " + dataList.get(position), Toast.LENGTH_SHORT).show();
        });

        deleteButton.setOnClickListener(v -> {
            if (selectedPosition != -1 && selectedPosition < dataList.size()) {
                dataList.remove(selectedPosition);      // Remove from list
                cityAdapter.notifyDataSetChanged();     // Refresh the list view!
                selectedPosition = -1;                  // Reset 
            } else {
                Toast.makeText(MainActivity.this, "Please select a city first", Toast.LENGTH_SHORT).show();
            }
        });



    }



}