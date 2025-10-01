package com.example.lvle_emotilog;

import androidx.annotation.NonNull;

public class EmotionCount {
    @NonNull public String emotion; // enum name
    public int count;

    public EmotionCount(@NonNull String emotion, int count) {
        this.emotion = emotion;
        this.count = count;
    }

    @NonNull
    public String getEmotion() {
        return this.emotion;
    }
}
