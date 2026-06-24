package com.example.alltopicinone;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ImageVisibility extends AppCompatActivity {
    ImageView myImage;
    TextView tvStatus, tvStateLabel;
    Button btnVisible, btnInvisible, btnGone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_image_visibility);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        myImage = findViewById(R.id.myImage);
        tvStatus = findViewById(R.id.tvStatus);
        tvStateLabel = findViewById(R.id.tvStateLabel);
        btnVisible = findViewById(R.id.btnVisible);
        btnInvisible = findViewById(R.id.btnInvisible);
        btnGone = findViewById(R.id.btnGone);

        btnVisible.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myImage.setVisibility(View.VISIBLE);
                tvStatus.setText("VISIBLE");
                tvStatus.setBackgroundResource(R.drawable.badge_green);
                tvStateLabel.setText("Image is currently visible");
            }
        });

        btnInvisible.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myImage.setVisibility(View.INVISIBLE);
                tvStatus.setText("INVISIBLE");
                tvStatus.setBackgroundResource(R.drawable.btn_orange);
                tvStateLabel.setText("Image is invisible (space reserved)");
            }
        });

        btnGone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myImage.setVisibility(View.GONE);
                tvStatus.setText("GONE");
                tvStatus.setBackgroundResource(R.drawable.btn_red);
                tvStateLabel.setText("Image is gone (no space)");
            }
        });
    }//last_brac_start
}//last_brac_finished