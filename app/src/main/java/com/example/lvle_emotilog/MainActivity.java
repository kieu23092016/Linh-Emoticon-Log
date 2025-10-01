package com.example.lvle_emotilog;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    private MainViewModel mainViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialButton btn = findViewById(R.id.btnSummary);
        btn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, EmoticonActivity.class))
        );

        mainViewModel = new ViewModelProvider(this).get(MainViewModel.class);

        Map<Integer, Emotion> emotion = new HashMap<>();
        emotion.put(R.id.btnHappy, Emotion.HAPPY);
        emotion.put(R.id.btnSad, Emotion.SAD);
        emotion.put(R.id.btnAngry, Emotion.ANGRY);
        emotion.put(R.id.btnCool, Emotion.COOL);
        emotion.put(R.id.btnSleepy, Emotion.SLEEPY);
        emotion.put(R.id.btnLove, Emotion.LOVE);
        emotion.put(R.id.btnGrateful, Emotion.GRATEFUL);
        emotion.put(R.id.btnExcited, Emotion.EXCITED);
        emotion.put(R.id.btnAnxious, Emotion.ANXIOUS);

        for (Map.Entry<Integer, Emotion> entry : emotion.entrySet()) {
            final Emotion emotionValue = entry.getValue();
            final int viewId = entry.getKey();

            findViewById(viewId).setOnClickListener(v ->
                    mainViewModel.log(emotionValue, System.currentTimeMillis()));
        }
    }
}
