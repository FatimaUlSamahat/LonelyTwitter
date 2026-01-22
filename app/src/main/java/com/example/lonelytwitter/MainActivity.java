package com.example.lonelytwitter;

import android.os.Bundle;
import android.util.Log;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Date;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    private static final String TAG = "LonelyTwitter";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Tweet normalTweet = new NormalTweet("");
        Tweet importantTweet = new ImportantTweet("EXAM TOMORROW");
        Tweet normalTweet2 = new NormalTweet(new Date(),"hello world");
        Tweet importantTweet2 = new ImportantTweet(new Date(),"PAY ATTENTION");
        ArrayList<Tweet> tweetList = new ArrayList<>();
        tweetList.add(normalTweet);
        tweetList.add(importantTweet);
        tweetList.add(normalTweet2);
        tweetList.add(importantTweet2);
        for (Tweet t:tweetList)
        {
            Log.d(TAG,"Message:"+t.getMessage()+"   | Date: "+t.getDate()+"   | Important? "+t.isImportant());
        }
        Mood happy = new HappyMood();
        Mood sad = new SadMood(new Date());
        Log.d(TAG,"Mood1:"+happy.getMoodString()+" | Date: "+ happy.getDate());
        Log.d(TAG,"Mood2:"+sad.getMoodString()+" | Date: "+sad.getDate());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}