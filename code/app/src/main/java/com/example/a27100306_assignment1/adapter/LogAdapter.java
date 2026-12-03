package com.example.a27100306_assignment1.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a27100306_assignment1.R;
import com.example.a27100306_assignment1.model.EmotionLog;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

// Binds emotion logs to a RecyclerView list.
public class LogAdapter extends RecyclerView.Adapter<LogAdapter.LogViewHolder> {
    private final List<EmotionLog> logs;
    private final SimpleDateFormat formatter;

    public LogAdapter(List<EmotionLog> logs) {
        this.logs = logs;
        this.formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    }

    @NonNull
    @Override
    public LogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_log, parent, false);
        return new LogViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LogViewHolder holder, int position) {
        EmotionLog log = logs.get(position);
        holder.nameText.setText(log.getEmotion().getName());
        holder.timeText.setText(formatter.format(log.getTimestamp()));

        int iconResId = log.getEmotion().getIconResId();
        if (iconResId != 0) {
            holder.iconView.setVisibility(View.VISIBLE);
            holder.iconView.setImageResource(iconResId);
        } else {
            holder.iconView.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return logs.size();
    }

    static class LogViewHolder extends RecyclerView.ViewHolder {
        final ImageView iconView;
        final TextView nameText;
        final TextView timeText;

        LogViewHolder(@NonNull View itemView) {
            super(itemView);
            iconView = itemView.findViewById(R.id.image_log_icon);
            nameText = itemView.findViewById(R.id.text_log_name);
            timeText = itemView.findViewById(R.id.text_log_time);
        }
    }
}
