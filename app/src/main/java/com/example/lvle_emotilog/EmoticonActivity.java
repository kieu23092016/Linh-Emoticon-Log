package com.example.lvle_emotilog;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.DatePicker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProvider;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class EmoticonActivity extends AppCompatActivity {

    private long dayStart;                 // millis at 00:00 local for selected day
    private BarChart chart;
    private MaterialTextView tvDate;
    private MainViewModel mainViewModel;

    private final MediatorLiveData<Map<Emotion, Integer>> emotionCountsMap = new MediatorLiveData<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        chart  = findViewById(R.id.barChart);
        tvDate = findViewById(R.id.tvSummaryDate);
        MaterialButton btnPick = findViewById(R.id.btnPickDate);
        MaterialButton btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        // default to *today* 00:00
        dayStart = startOfDayMs(System.currentTimeMillis());
        updateTitle();
        styleChart();
        loadCountsBetween(dayStart, endOfDayMs(dayStart));

        btnPick.setOnClickListener(v -> showDatePicker());
    }

    private void updateTitle() {
        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        tvDate.setText("Summary • " + fmt.format(dayStart));
    }

    private static long startOfDayMs(long now) {
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(now);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c.getTimeInMillis();
    }

    private void styleChart() {
        chart.setDrawGridBackground(false);
        chart.getAxisRight().setEnabled(false);
        chart.getLegend().setEnabled(false);
        Description d = new Description();
        d.setText("");
        chart.setDescription(d);

        XAxis x = chart.getXAxis();
        x.setPosition(XAxis.XAxisPosition.BOTTOM);
        x.setGranularity(1f);
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(dayStart);
        DatePickerDialog dlg = new DatePickerDialog(
                this,
                (DatePicker dp, int y, int m, int d) -> {
                    Calendar sel = Calendar.getInstance();
                    sel.set(y, m, d, 0, 0, 0);
                    sel.set(Calendar.MILLISECOND, 0);
                    dayStart = sel.getTimeInMillis();
                    updateTitle();
                    loadCountsBetween(dayStart, endOfDayMs(dayStart));
                },
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)
        );
        dlg.show();
    }

    private void renderCountsForDay(Map<Emotion, Integer> result) {
        List<BarEntry> entries = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        int index = 0;
        for (Map.Entry<Emotion, Integer> entry : result.entrySet()) {
            entries.add(new BarEntry(index, entry.getValue())); // index = x-axis, value = count
            labels.add(entry.getKey().emoji); // hoặc entry.getKey().label nếu muốn chữ
            index++;
        }

        BarDataSet set = new BarDataSet(entries, "Counts");
        set.setValueTextColor(0xFFF5F3E6);
        BarData data = new BarData(set);
        data.setBarWidth(0.8f);

        chart.setData(data);
        chart.getXAxis().setValueFormatter(new IndexAxisValueFormatter(labels));
        chart.invalidate();
        XAxis xAxis = chart.getXAxis();
        xAxis.setGranularity(1f); // mỗi label cách nhau 1 đơn vị
        xAxis.setGranularityEnabled(true);
        xAxis.setLabelCount(labels.size());
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
    }

    private static long endOfDayMs(long start) {
        return start + 24L * 60 * 60 * 1000;
    }

    private void loadCountsBetween(long start, long end) {
        Map<Emotion, Integer> result = new HashMap<>();
        mainViewModel = new ViewModelProvider(this).get(MainViewModel.class);
        mainViewModel.countsForDay(start, end).observe(this, emotionCounts -> {
            for (Emotion emotion: Emotion.values()) {
                EmotionCount ec = emotionCounts.stream()
                        .filter(e -> Objects.equals(e.getEmotion(), emotion.name()))
                        .findFirst()
                        .orElse(null);

                result.put(emotion, ec != null ? ec.count : 0);
            }
            renderCountsForDay(result);
        });
    }
}
