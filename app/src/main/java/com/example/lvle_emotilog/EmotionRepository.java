package com.example.lvle_emotilog;


import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.example.lvle_emotilog.Emotion;
import com.example.lvle_emotilog.EmotionCount;
import com.example.lvle_emotilog.EmotionLog;

public class EmotionRepository {
    private final EmotionLogDao dao;
    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public EmotionRepository(Context ctx) {
        dao = AppDatabase.get(ctx).emotionLogDao();
    }

    public void log(Emotion e, long whenMs) {
        io.execute(() -> dao.insert(new EmotionLog(e, whenMs)));
    }

    public LiveData<List<EmotionLog>> logsInRange(long start, long end) {
        return dao.logsInRange(start, end);
    }

    public LiveData<List<EmotionCount>> countsForDay(long start, long end) {
        return dao.countsForDay(start, end);
    }

    public void wipe() { io.execute(dao::nuke); }
}

