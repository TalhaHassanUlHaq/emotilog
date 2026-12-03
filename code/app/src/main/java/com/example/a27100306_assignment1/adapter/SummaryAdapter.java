package com.example.a27100306_assignment1.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a27100306_assignment1.R;
import com.example.a27100306_assignment1.model.Emotion;

import java.util.List;
import java.util.Locale;

// Shows counts and percentages for each emotion.
public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.SummaryViewHolder> {
    public static class SummaryItem {
        private final Emotion emotion;
        private final int count;
        private final double percent;

        public SummaryItem(Emotion emotion, int count, double percent) {
            this.emotion = emotion;
            this.count = count;
            this.percent = percent;
        }

        public Emotion getEmotion() {
            return emotion;
        }

        public int getCount() {
            return count;
        }

        public double getPercent() {
            return percent;
        }
    }

    private final List<SummaryItem> items;

    public SummaryAdapter(List<SummaryItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public SummaryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_summary, parent, false);
        return new SummaryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SummaryViewHolder holder, int position) {
        SummaryItem item = items.get(position);
        holder.nameText.setText(item.getEmotion().getName());
        holder.countText.setText(String.valueOf(item.getCount()));
        holder.percentText.setText(String.format(Locale.getDefault(), "%.0f%%", item.getPercent()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class SummaryViewHolder extends RecyclerView.ViewHolder {
        final TextView nameText;
        final TextView countText;
        final TextView percentText;

        SummaryViewHolder(@NonNull View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.text_summary_name);
            countText = itemView.findViewById(R.id.text_summary_count);
            percentText = itemView.findViewById(R.id.text_summary_percent);
        }
    }
}
