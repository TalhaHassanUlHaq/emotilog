package com.example.a27100306_assignment1.manager;

import com.example.a27100306_assignment1.model.Emotion;
import com.example.a27100306_assignment1.model.EmotionLog;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EmotionManager {
    private static EmotionManager instance;
    private final List<EmotionLog> logs;
    private final List<Emotion> availableEmotions;

    private EmotionManager() {
        logs = new ArrayList<>();
        availableEmotions = new ArrayList<>();
        loadDefaultEmotions();
    }

    public static EmotionManager getInstance() {
        if (instance == null) {
            instance = new EmotionManager();
        }
        return instance;
    }

    private void loadDefaultEmotions() {
        availableEmotions.add(new Emotion(1, "😊 Happy", android.R.drawable.btn_star_big_on));
        availableEmotions.add(new Emotion(2, "😢 Sad", android.R.drawable.ic_menu_help));
        availableEmotions.add(new Emotion(3, "😡 Angry", android.R.drawable.ic_delete));
        availableEmotions.add(new Emotion(4, "😌 Calm", android.R.drawable.ic_menu_gallery));
        availableEmotions.add(new Emotion(5, "🤩 Excited", android.R.drawable.ic_menu_compass));
        availableEmotions.add(new Emotion(6, "😴 Tired", android.R.drawable.ic_lock_idle_alarm));
    }

    public List<Emotion> getAvailableEmotions() {
        return new ArrayList<>(availableEmotions);
    }

    public void updateEmotion(int index, Emotion emotion) {
        if (index >= 0 && index < availableEmotions.size()) {
            availableEmotions.set(index, emotion);
        }
    }

    public void addEmotion(Emotion emotion) {
        availableEmotions.add(emotion);
    }

    public void removeEmotion(int index) {
        if (index >= 0 && index < availableEmotions.size()) {
            availableEmotions.remove(index);
        }
    }

    public void resetEmotions() {
        availableEmotions.clear();
        loadDefaultEmotions();
    }

    public void addLog(Emotion emotion) {
        if (emotion == null) {
            return;
        }
        logs.add(new EmotionLog(emotion));
    }

    public List<EmotionLog> getAllLogs() {
        return new ArrayList<>(logs);
    }

    public List<EmotionLog> getLogsByDate(Date date) {
        List<EmotionLog> result = new ArrayList<>();
        if (date == null) {
            return result;
        }
        for (EmotionLog log : logs) {
            if (isSameDay(date, new Date(log.getTimestamp()))) {
                result.add(log);
            }
        }
        return result;
    }

    public Map<Emotion, Integer> getDailyCounts(Date date) {
        Map<Emotion, Integer> counts = new LinkedHashMap<>();
        if (date == null) {
            return counts;
        }
        for (EmotionLog log : getLogsByDate(date)) {
            Emotion emotion = log.getEmotion();
            int current = counts.containsKey(emotion) ? counts.get(emotion) : 0;
            counts.put(emotion, current + 1);
        }
        return counts;
    }

    public void clearLogs() {
        logs.clear();
    }

    private boolean isSameDay(Date first, Date second) {
        Calendar firstCal = Calendar.getInstance();
        Calendar secondCal = Calendar.getInstance();
        firstCal.setTime(first);
        secondCal.setTime(second);
        return firstCal.get(Calendar.YEAR) == secondCal.get(Calendar.YEAR)
                && firstCal.get(Calendar.DAY_OF_YEAR) == secondCal.get(Calendar.DAY_OF_YEAR);
    }
}