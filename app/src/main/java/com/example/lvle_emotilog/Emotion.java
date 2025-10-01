package com.example.lvle_emotilog;

public enum Emotion {
    HAPPY("Happy", "😊"),
    COOL("Cool", "🙂"),
    SLEEPY("Sleepy", "😐"),
    SAD("Sad", "☹️"),
    ANGRY("Angry", "😠"),
    EXCITED("Excited", "🤩"),
    GRATEFUL("Grateful", "🙏"),
    LOVE("Love", "😵"),
    ANXIOUS("Anxious", "🥱");

    public final String label;
    public final String emoji;
    Emotion(String label, String emoji) { this.label = label; this.emoji = emoji; }
}