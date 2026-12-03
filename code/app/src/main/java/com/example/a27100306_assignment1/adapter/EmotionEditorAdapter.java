package com.example.a27100306_assignment1.adapter;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a27100306_assignment1.R;
import com.example.a27100306_assignment1.model.Emotion;

import java.util.List;

// Adapter for editing emotions in the editor screen.
public class EmotionEditorAdapter extends RecyclerView.Adapter<EmotionEditorAdapter.EditorViewHolder> {

    public interface OnEmotionUpdateListener {
        void onUpdate(int position, String newName);
    }

    public interface OnEmotionDeleteListener {
        void onDelete(int position);
    }

    private final List<Emotion> emotions;
    private final OnEmotionUpdateListener updateListener;
    private final OnEmotionDeleteListener deleteListener;

    public EmotionEditorAdapter(List<Emotion> emotions,
                                OnEmotionUpdateListener updateListener,
                                OnEmotionDeleteListener deleteListener) {
        this.emotions = emotions;
        this.updateListener = updateListener;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public EditorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_emotion_editor, parent, false);
        return new EditorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EditorViewHolder holder, int position) {
        Emotion emotion = emotions.get(position);
        holder.editName.setText(emotion.getName());

        holder.editName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                int pos = holder.getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    updateListener.onUpdate(pos, s.toString().trim());
                }
            }
        });

        holder.buttonDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                deleteListener.onDelete(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return emotions.size();
    }

    static class EditorViewHolder extends RecyclerView.ViewHolder {
        final EditText editName;
        final ImageButton buttonDelete;

        EditorViewHolder(@NonNull View itemView) {
            super(itemView);
            editName = itemView.findViewById(R.id.edit_emotion_name);
            buttonDelete = itemView.findViewById(R.id.button_delete_emotion);
        }
    }
}
