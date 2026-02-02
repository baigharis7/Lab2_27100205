package com.example.lab2_27100205;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ListView cityList;
        ArrayAdapter<String> cityAdapter;
        ArrayList<String> dataList;

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);

        String []cities = {"Edmonton"  ,"Vancouver" ,"Moscow", "Sydney", "Berlin" ,"Vienna", "Tokyo" ,"Beijing","Osaka" ,"Islamabad"};

        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);



        final int[] selectedIndex = {-1};

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex[0] = position;
        });

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            android.app.AlertDialog.Builder dialog =
                    new android.app.AlertDialog.Builder(this);

            android.widget.EditText input = new android.widget.EditText(this);
            dialog.setTitle("Add City");
            dialog.setView(input);

            dialog.setPositiveButton("CONFIRM", (d, w) -> {
                dataList.add(input.getText().toString());
                cityAdapter.notifyDataSetChanged();
            });

            dialog.setNegativeButton("CANCEL", null);
            dialog.show();
        });

        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            if (selectedIndex[0] != -1) {
                dataList.remove(selectedIndex[0]);
                cityAdapter.notifyDataSetChanged();
                selectedIndex[0] = -1;
            }
        });



    }
}