package com.example.lvle_emotilog;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

import com.example.lvle_emotilog.EmotionLog;
import com.example.lvle_emotilog.EmotionCount;

@Dao
public interface EmotionLogDao {

    @Insert
    void insert(EmotionLog log);

    @Query("DELETE FROM emotion_logs")
    void nuke();

    // All logs in [start, end)
    @Query("SELECT * FROM emotion_logs WHERE timestampMs >= :startMs AND timestampMs < :endMs ORDER BY timestampMs DESC")
    LiveData<List<EmotionLog>> logsInRange(long startMs, long endMs);

    // Counts per emotion for a day range [start, end)
    @Query("SELECT emotion AS emotion, COUNT(*) AS count " +
            "FROM emotion_logs " +
            "WHERE timestampMs >= :startMs AND timestampMs < :endMs " +
            "GROUP BY emotion")
    LiveData<List<EmotionCount>> countsForDay(long startMs, long endMs);
}
