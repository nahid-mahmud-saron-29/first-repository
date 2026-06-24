package com.example.alltopicinone;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Leap_year extends AppCompatActivity {
        Button btnCheck;
        EditText etYear;
        LinearLayout resultCard;
        TextView tvResultIcon, tvResultYear, tvResultText, tvResultNote;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_leap_year);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnCheck = findViewById(R.id.btnCheck);
        etYear = findViewById(R.id.etYear);
        tvResultIcon = findViewById(R.id.tvResultIcon);
        tvResultYear = findViewById(R.id.tvResultYear);
        tvResultText = findViewById(R.id.tvResultText);
        tvResultNote = findViewById(R.id.tvResultNote);
        resultCard = findViewById(R.id.resultCard);
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = etYear.getText().toString();
                if (input.isEmpty()) {
                    etYear.setError("Please enter a year!");
                    return;
                }

                int year = Integer.parseInt(input);
                boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

                resultCard.setVisibility(View.VISIBLE);
                tvResultYear.setText(String.valueOf(year));

                if (isLeap) {
                    tvResultIcon.setText("✅");
                    tvResultText.setText("is a Leap Year!");
                    tvResultNote.setText("February has 29 days");
                    tvResultYear.setTextColor(android.graphics.Color.parseColor("#3730a3"));
                } else {
                    tvResultIcon.setText("❌");
                    tvResultText.setText("is NOT a Leap Year!");
                    tvResultNote.setText("February has 28 days");
                    tvResultYear.setTextColor(android.graphics.Color.parseColor("#e74c3c"));
                }
            }
        });
    }//last_brac_start
}//last_brac_finished