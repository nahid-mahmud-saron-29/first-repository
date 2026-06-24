package com.example.alltopicinone;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class MainActivity2 extends AppCompatActivity {
        ImageView ivNewsImage_main2;
        TextView tvCategory_main2, tvTitle_main2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ivNewsImage_main2 = findViewById(R.id.ivNewsImage_main2);
        tvCategory_main2 = findViewById(R.id.tvCategory_main2);
        tvTitle_main2 = findViewById(R.id.tvTitle_main2);

        // static variable লাগবে না
        String category = getIntent().getStringExtra("CATEGORY");  // Intent থেকে নাও
        String title = getIntent().getStringExtra("TITLE");
        String imageUrl = getIntent().getStringExtra("IMAGE_URL");

        tvCategory_main2.setText(category);
        tvTitle_main2.setText(title);
        Glide.with(this).load(imageUrl).into(ivNewsImage_main2);

    }//last_brac_first
}//last_brac_second