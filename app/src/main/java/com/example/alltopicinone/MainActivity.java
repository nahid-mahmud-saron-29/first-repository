package com.example.alltopicinone;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText searchBar;

    // Shobgulo layout variable ekhane strictly standard rupaon kora ache
    LinearLayout linear_image_visibility_main, linear_leap_year_main, linear_number_main,
            linear_pdf_main, linear_music_main, linear_newspaper_main,
            linear_ecommerce_main, linear_animation_main, linear_todolist_main, linear_contact_main;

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

        // Initialize elements
        searchBar = findViewById(R.id.searchBar);
        linear_image_visibility_main = findViewById(R.id.linear_image_visibility_main);
        linear_leap_year_main = findViewById(R.id.linear_leap_year_main);
        linear_number_main = findViewById(R.id.linear_number_main);
        linear_pdf_main = findViewById(R.id.linear_pdf_main);
        linear_music_main = findViewById(R.id.linear_music_main);
        linear_newspaper_main = findViewById(R.id.linear_newspaper_main);
        linear_ecommerce_main = findViewById(R.id.linear_ecommerce_main);
        linear_animation_main = findViewById(R.id.linear_animation_main);
        linear_todolist_main = findViewById(R.id.linear_todolist_main);
        linear_contact_main = findViewById(R.id.linear_contact_main);

        // Click listeners setup
        linear_image_visibility_main.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ImageVisibility.class)));
        linear_leap_year_main.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Leap_year.class)));
        linear_newspaper_main.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, NewsPaper.class)));

        // Live Search Text Watcher
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();
                filterCards(query);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    // Method to filter cards based on user input
    private void filterCards(String query) {
        if (query.isEmpty()) {
            linear_image_visibility_main.setVisibility(View.VISIBLE);
            linear_leap_year_main.setVisibility(View.VISIBLE);
            linear_number_main.setVisibility(View.VISIBLE);
            linear_pdf_main.setVisibility(View.VISIBLE);
            linear_music_main.setVisibility(View.VISIBLE);
            linear_newspaper_main.setVisibility(View.VISIBLE);
            linear_ecommerce_main.setVisibility(View.VISIBLE);
            linear_animation_main.setVisibility(View.VISIBLE);
            linear_todolist_main.setVisibility(View.VISIBLE);
            linear_contact_main.setVisibility(View.VISIBLE);
            return;
        }

        // Search tracking keywords mapped beautifully
        toggleVisibility(linear_image_visibility_main, "image visibility photo gallery hide", query);
        toggleVisibility(linear_leap_year_main, "leap year calendar dates year calculation", query);
        toggleVisibility(linear_number_main, "number trio math puzzle count sum", query);
        toggleVisibility(linear_pdf_main, "pdf reader book document office viewer", query);
        toggleVisibility(linear_music_main, "music audio song player mp3 tracks sound", query);
        toggleVisibility(linear_newspaper_main, "newspaper magazine news feeds sports paper updates", query);
        toggleVisibility(linear_ecommerce_main, "e commerce shop store product buy purchase sell item market", query);
        toggleVisibility(linear_animation_main, "animation motion graphics design moving transition lottie", query);
        toggleVisibility(linear_todolist_main, "to do list task plan organizer note checklist schedule", query);
        toggleVisibility(linear_contact_main, "contact us call support info address email phone details", query);
    }

    // Helper method to toggle layout visibility safely
    private void toggleVisibility(LinearLayout layout, String keyword, String query) {
        if (keyword.contains(query)) {
            layout.setVisibility(View.VISIBLE);
        } else {
            layout.setVisibility(View.GONE);
        }
    }
}