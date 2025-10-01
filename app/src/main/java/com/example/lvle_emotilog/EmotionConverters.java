package com.example.lvle_emotilog;

import androidx.room.TypeConverter;

public class EmotionConverters {
    @TypeConverter
    public static String fromEmotion(Emotion e) { return e == null ? null : e.name(); }

    @TypeConverter
    public static Emotion toEmotion(String s) { return s == null ? null : Emotion.valueOf(s); }
}