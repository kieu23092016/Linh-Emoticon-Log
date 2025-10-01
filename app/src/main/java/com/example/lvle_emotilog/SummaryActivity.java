//package com.example.lvle_emotilog;
//
//import android.app.DatePickerDialog;
//import android.os.Bundle;
//import android.widget.DatePicker;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.lifecycle.ViewModelProvider;
//
//import com.github.mikephil.charting.charts.BarChart;
//import com.github.mikephil.charting.components.Description;
//import com.github.mikephil.charting.components.XAxis;
//import com.github.mikephil.charting.data.BarData;
//import com.github.mikephil.charting.data.BarDataSet;
//import com.github.mikephil.charting.data.BarEntry;
//import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
//import com.google.android.material.button.MaterialButton;
//import com.google.android.material.textview.MaterialTextView;
//
//import org.json.JSONArray;
//import org.json.JSONObject;
//
//import java.text.SimpleDateFormat;
//import java.util.AbstractMap;
//import java.util.ArrayList;
//import java.util.Calendar;
//import java.util.EnumMap;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Locale;
//import java.util.Map;
//
//public class SummaryActivity extends AppCompatActivity {
//
//    // --- Minimal model ---
//    public enum Emotion {
//        HAPPY("😀"), CALM("😌"), SLEEPY("😐"),
//        EXCITED("🤩"), GRATEFUL("🙏"), SAD("😢"),
//        ANGRY("😡"), STRESSED("😬"), TIRED("😴");
//        public final String emoji;
//        Emotion(String e) { this.emoji = e; }
//    }
//
//    private long dayStart;                 // millis at 00:00 local for selected day
//    private BarChart chart;
//    private MaterialTextView tvDate;
//
//    private MainViewModel mainViewModel = new ViewModelProvider(this).get(MainViewModel.class);
//
//    private final Emotion[] ORDER = new Emotion[]{
//            Emotion.HAPPY, Emotion.CALM, Emotion.SLEEPY,
//            Emotion.EXCITED, Emotion.GRATEFUL, Emotion.SAD,
//            Emotion.ANGRY, Emotion.STRESSED, Emotion.TIRED
//    };
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_summary);
//
//        chart  = findViewById(R.id.barChart);
//        tvDate = findViewById(R.id.tvSummaryDate);
//        MaterialButton btnPick = findViewById(R.id.btnPickDate);
//        MaterialButton btnBack = findViewById(R.id.btnBack);
//
//        btnBack.setOnClickListener(v -> finish());
//
//        // default to *today* 00:00
//        dayStart = startOfDayMs(System.currentTimeMillis());
//        updateTitle();
//        styleChart();
//        renderCountsForDay();
//
//        btnPick.setOnClickListener(v -> showDatePicker());
//    }
//
//    // ---------- UI helpers ----------
//    private void styleChart() {
//        chart.setDrawGridBackground(false);
//        chart.getAxisRight().setEnabled(false);
//        chart.getLegend().setEnabled(false);
//        Description d = new Description();
//        d.setText("");
//        chart.setDescription(d);
//
//        XAxis x = chart.getXAxis();
//        x.setPosition(XAxis.XAxisPosition.BOTTOM);
//        x.setGranularity(1f);
//    }
//
//    private void updateTitle() {
//        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
//        tvDate.setText("Summary • " + fmt.format(dayStart));
//    }
//
//    private void showDatePicker() {
//        Calendar c = Calendar.getInstance();
//        c.setTimeInMillis(dayStart);
//        DatePickerDialog dlg = new DatePickerDialog(
//                this,
//                (DatePicker dp, int y, int m, int d) -> {
//                    Calendar sel = Calendar.getInstance();
//                    sel.set(y, m, d, 0, 0, 0);
//                    sel.set(Calendar.MILLISECOND, 0);
//                    dayStart = sel.getTimeInMillis();
//                    updateTitle();
//                    renderCountsForDay();
//                },
//                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)
//        );
//        dlg.show();
//    }
//
//    private void renderCountsForDay() {
//        long start = dayStart;
//        long end   = endOfDayMs(dayStart);
//
//        Map<Emotion,Integer> counts = loadCountsBetween(start, end);
//
//        ArrayList<BarEntry> entries = new ArrayList<>();
//        ArrayList<String> labels = new ArrayList<>();
//        for (int i = 0; i < ORDER.length; i++) {
//            Emotion e = ORDER[i];
//            int c = counts.getOrDefault(e, 0);
//            entries.add(new BarEntry(i, c));
//            labels.add(e.emoji);
//        }
//
//        BarDataSet set = new BarDataSet(entries, "Counts");
//        set.setValueTextColor(0xFFF5F3E6);
//        BarData data = new BarData(set);
//        data.setBarWidth(0.8f);
//
//        chart.setData(data);
//        chart.getXAxis().setValueFormatter(new IndexAxisValueFormatter(labels));
//        chart.invalidate();
//    }
//
//    // ---------- Storage: read from SharedPreferences JSON ----------
//    // We expect logs stored under SP "emotilog_sp", key "logs_json", each item: {"emotion":"HAPPY","ts":1696030000000}
//    private Map<Emotion,Integer> loadCountsBetween(long start, long end) {
//        Map<Emotion,Integer> map = new HashMap<>();
//        for (Emotion e : Emotion.values()) map.put(e, 0);
//
//        String json = getSharedPreferences("emotilog_sp", MODE_PRIVATE)
//                .getString("logs_json", "[]");
//
//        // Lấy ra thông tin của các emoji từ DB
//        List<EmotionCount> emotionCountList = mainViewModel.countsForDay(start, end).getValue();
////        for (EmotionCount p: emotionCountList) {
////            if (map.keySet().stream().filter((Emotion emo) => p.getEmotion())) {
////
////            }
////        }
//
//        try {
//            JSONArray arr = new JSONArray(json);
//            for (int i = 0; i < arr.length(); i++) {
//                JSONObject o = arr.getJSONObject(i);
//                String name = o.getString("emotion");
//                long ts = o.getLong("ts");
//                if (ts >= start && ts < end) {
//                    Emotion e = Emotion.valueOf(name);
//                    map.put(e, map.get(e) + 1);
//                }
//            }
//        } catch (Exception ignored) {}
//        return map;
//    }
//
//    // ---------- Date helpers ----------
//    private static long startOfDayMs(long now) {
//        Calendar c = Calendar.getInstance();
//        c.setTimeInMillis(now);
//        c.set(Calendar.HOUR_OF_DAY, 0);
//        c.set(Calendar.MINUTE, 0);
//        c.set(Calendar.SECOND, 0);
//        c.set(Calendar.MILLISECOND, 0);
//        return c.getTimeInMillis();
//    }
//    private static long endOfDayMs(long start) {
//        return start + 24L * 60 * 60 * 1000;
//    }
//}
