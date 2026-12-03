package com.example.a27100306_assignment1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.a27100306_assignment1.adapter.EmotionEditorAdapter;
import com.example.a27100306_assignment1.databinding.FragmentEmotionEditorBinding;
import com.example.a27100306_assignment1.manager.EmotionManager;
import com.example.a27100306_assignment1.model.Emotion;

import java.util.List;

// Editor screen for customizing emotions.
public class EmotionEditorFragment extends Fragment {

    private FragmentEmotionEditorBinding binding;
    private EmotionEditorAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEmotionEditorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<Emotion> emotions = EmotionManager.getInstance().getAvailableEmotions();
        adapter = new EmotionEditorAdapter(emotions, this::onEmotionUpdated, this::onEmotionDeleted);

        binding.recyclerEmotions.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerEmotions.setAdapter(adapter);

        binding.buttonResetEmotions.setOnClickListener(v -> {
            EmotionManager.getInstance().resetEmotions();
            adapter.notifyDataSetChanged();
            Toast.makeText(requireContext(), "Emotions reset to default", Toast.LENGTH_SHORT).show();
        });
    }

    private void onEmotionUpdated(int position, String newName) {
        List<Emotion> emotions = EmotionManager.getInstance().getAvailableEmotions();
        if (position >= 0 && position < emotions.size()) {
            Emotion old = emotions.get(position);
            Emotion updated = new Emotion(old.getId(), newName, old.getIconResId());
            EmotionManager.getInstance().updateEmotion(position, updated);
            Toast.makeText(requireContext(), "Emotion updated", Toast.LENGTH_SHORT).show();
        }
    }

    private void onEmotionDeleted(int position) {
        EmotionManager.getInstance().removeEmotion(position);
        adapter.notifyItemRemoved(position);
        Toast.makeText(requireContext(), "Emotion removed", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}