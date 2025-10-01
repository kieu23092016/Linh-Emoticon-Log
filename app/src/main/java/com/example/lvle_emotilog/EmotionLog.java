package com.example.lvle_emotilog;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "emotion_logs")
public class EmotionLog {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public Emotion emotion;   // uses TypeConverter above
    public long timestampMs;  // System.currentTimeMillis()

    public EmotionLog(Emotion emotion, long timestampMs) {
        this.emotion = emotion;
        this.timestampMs = timestampMs;
    }
}

