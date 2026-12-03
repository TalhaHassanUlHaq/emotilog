package com.example.a27100306_assignment1.model;

// Represents a logged emotion event.
public class EmotionLog {
    private final Emotion emotion;
    private final long timestamp;

    public EmotionLog(Emotion emotion) {
        this.emotion = emotion;
        this.timestamp = System.currentTimeMillis();
    }

    public Emotion getEmotion() {
        return emotion;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
