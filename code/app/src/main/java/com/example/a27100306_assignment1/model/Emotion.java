package com.example.a27100306_assignment1.model;

import java.util.Objects;

// Represents a selectable emotion.
public class Emotion {
    private final int id;
    private final String name;
    private final int iconResId;

    public Emotion(int id, String name, int iconResId) {
        this.id = id;
        this.name = name;
        this.iconResId = iconResId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getIconResId() {
        return iconResId;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Emotion)) {
            return false;
        }
        Emotion emotion = (Emotion) other;
        return id == emotion.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
