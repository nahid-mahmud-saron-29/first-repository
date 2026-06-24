 package com.example.alltopicinone;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.HashMap;

 public class NewsPaper extends AppCompatActivity {
    HashMap <String, String > hashMap_one;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_news_paper);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        listView = findViewById(R.id.listView);

        data();

        MyAdapter myAdapter = new MyAdapter();
        listView.setAdapter(myAdapter);

    }//last_brac_first
    public class MyAdapter extends BaseAdapter{
        LayoutInflater layoutInflater;
        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            layoutInflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View myView = layoutInflater.inflate(R.layout.layout,parent,false);
            ImageView ivNewsImage = myView.findViewById(R.id.ivNewsImage);
            TextView tvCategory = myView.findViewById(R.id.tvCategory);
            TextView tvNewsTitle = myView.findViewById(R.id.tvNewsTitle);
            LinearLayout linearLayout = myView.findViewById(R.id.linearLayout);

            HashMap<String, String > hashMap_two = arrayList.get(position);
            String category = hashMap_two.get("TvCategory");
            tvCategory.setText(category);

            String title = hashMap_two.get("TvTitle");
            tvNewsTitle.setText(title);

            String image = hashMap_two.get("TvImage");
            Glide.with(NewsPaper.this).load(image).into(ivNewsImage);

            linearLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent myInt = new Intent(NewsPaper.this, MainActivity2.class);
                    myInt.putExtra("CATEGORY", category);  // Intent এ দাও
                    myInt.putExtra("TITLE", title);
                    myInt.putExtra("IMAGE_URL", image);
                    startActivity(myInt);
                }
            });

            return myView;
        }
    }//last_brac_myAdapter
     public void data(){
         // News 1: Technology
         hashMap_one = new HashMap<>();
         hashMap_one.put("TvCategory", "TECHNOLOGY");
         hashMap_one.put("TvTitle", "The Future of AI: How Magazines are Adapting to the Digital Era");
         hashMap_one.put("TvImage", "https://i.guim.co.uk/img/media/52cfaaf2f09d391676efbb5f95a7951bce0d0cc4/1066_0_5331_4265/master/5331.jpg?width=220&dpr=2&s=none&crop=5%3A4"); // Link ekhane boshabe
         arrayList.add(hashMap_one);

         // News 2: Sports
         hashMap_one = new HashMap<>();
         hashMap_one.put("TvCategory", "SPORTS");
         hashMap_one.put("TvTitle", "Underdog Team Triumphs in Thrilling Championship Final Match");
         hashMap_one.put("TvImage", "https://digitalhub.fifa.com/transform/00d8d9b1-ef6b-402d-a5ff-9c8e1b1923cb/Egypt-Portraits-FIFA-World-Cup-2026?focuspoint=0.63,0.41&io=transform:fill,aspectratio:4x3,width:960&quality=75");
         arrayList.add(hashMap_one);

         // News 3: Business
         hashMap_one = new HashMap<>();
         hashMap_one.put("TvCategory", "BUSINESS");
         hashMap_one.put("TvTitle", "Global Market Trends: What Investors Need to Know for Next Quarter");
         hashMap_one.put("TvImage", "https://www.tbsnews.net/sites/default/files/styles/big_2/public/images/2026/06/22/starmer.png");
         arrayList.add(hashMap_one);

         // News 4: Lifestyle & Health
         hashMap_one = new HashMap<>();
         hashMap_one.put("TvCategory", "LIFESTYLE");
         hashMap_one.put("TvTitle", "5 Simple Daily Habits to Improve Mental Well-being and Productivity");
         hashMap_one.put("TvImage", "https://digitalhub.fifa.com/transform/040b9d7f-0e71-4ded-9682-388d84739059/Spain-v-Saudi-Arabia-Group-H-FIFA-World-Cup-2026?focuspoint=0.48,0.39&io=transform:fill,aspectratio:4x3,width:240&quality=75 ");
         arrayList.add(hashMap_one);

         // News 5: Science
         hashMap_one = new HashMap<>();
         hashMap_one.put("TvCategory", "SCIENCE");
         hashMap_one.put("TvTitle", "Deep Space Telescope Discovers Earth-like Planet in Distant Galaxy");
         hashMap_one.put("TvImage", "https://www.tbsnews.net/bangla/sites/default/files/styles/big_2/public/images/2026/06/20/easel002.jpg");
         arrayList.add(hashMap_one);

         // News 6: Entertainment
         hashMap_one = new HashMap<>();
         hashMap_one.put("TvCategory", "ENTERTAINMENT");
         hashMap_one.put("TvTitle", "Behind the Scenes: Streaming Platforms Reshaping the Cinema Industry");
         hashMap_one.put("TvImage", "https://digitalhub.fifa.com/transform/124d2740-614c-4fdd-924e-2b615cf20882/John-McGinn-Scotland?focuspoint=0.62,0.27&io=transform:fill,aspectratio:4x3,width:640&quality=75 ");
         arrayList.add(hashMap_one);

     }//last_brac_data
}//last_brac_second