package com.example.lvle_emotilog;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import com.example.lvle_emotilog.EmotionRepository;
import com.example.lvle_emotilog.Emotion;
import com.example.lvle_emotilog.EmotionCount;
import com.example.lvle_emotilog.EmotionLog;

public class MainViewModel extends AndroidViewModel {
    private final EmotionRepository repo;

    public MainViewModel(@NonNull Application app) {
        super(app);
        repo = new EmotionRepository(app.getApplicationContext());
    }

    public void log(Emotion e, long whenMs) {
        repo.log(e, whenMs);
    }

    public LiveData<List<EmotionLog>> logsInRange(long start, long end) {
        return repo.logsInRange(start, end);
    }

    public LiveData<List<EmotionCount>> countsForDay(long start, long end) {
        return repo.countsForDay(start, end);
    }

    public void wipeAll() { repo.wipe(); }
}
