package com.example.a27100306_assignment1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.a27100306_assignment1.databinding.FragmentEmotionBinding;
import com.example.a27100306_assignment1.manager.EmotionManager;
import com.example.a27100306_assignment1.model.Emotion;
import com.google.android.material.button.MaterialButton;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Main screen for logging emotions.
public class EmotionFragment extends Fragment {

    private FragmentEmotionBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEmotionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Load custom emotions from manager
        List<Emotion> availableEmotions = EmotionManager.getInstance().getAvailableEmotions();

        // Dynamically bind emotions to buttons (support up to 6 buttons)
        List<MaterialButton> emotionButtons = Arrays.asList(
            binding.buttonHappy,
            binding.buttonSad,
            binding.buttonAngry,
            binding.buttonCalm,
            binding.buttonExcited,
            binding.buttonTired
        );

        float defaultElevation = dpToPx(2f);
        float selectedElevation = dpToPx(8f);

        Map<Integer, Emotion> emotionMap = new HashMap<>();

        // Bind available emotions to buttons dynamically
        for (int i = 0; i < emotionButtons.size() && i < availableEmotions.size(); i++) {
            MaterialButton button = emotionButtons.get(i);
            Emotion emotion = availableEmotions.get(i);
            button.setText(emotion.getName());
            button.setVisibility(View.VISIBLE);
            emotionMap.put(button.getId(), emotion);
        }

        // Hide unused buttons if fewer emotions exist
        for (int i = availableEmotions.size(); i < emotionButtons.size(); i++) {
            emotionButtons.get(i).setVisibility(View.GONE);
        }

        View.OnClickListener emotionClickListener = v -> {
            Emotion emotion = emotionMap.get(v.getId());
            if (emotion != null) {
                EmotionManager.getInstance().addLog(emotion);
                Toast.makeText(requireContext(), R.string.emotion_logged, Toast.LENGTH_SHORT).show();
                updateSelection((MaterialButton) v, emotionButtons, defaultElevation, selectedElevation);
            }
        };

        binding.buttonHappy.setOnClickListener(emotionClickListener);
        binding.buttonSad.setOnClickListener(emotionClickListener);
        binding.buttonAngry.setOnClickListener(emotionClickListener);
        binding.buttonCalm.setOnClickListener(emotionClickListener);
        binding.buttonExcited.setOnClickListener(emotionClickListener);
        binding.buttonTired.setOnClickListener(emotionClickListener);

        binding.buttonViewLogs.setOnClickListener(v ->
                NavHostFragment.findNavController(EmotionFragment.this)
                        .navigate(R.id.action_EmotionFragment_to_LogListFragment)
        );

        binding.buttonViewSummary.setOnClickListener(v ->
                NavHostFragment.findNavController(EmotionFragment.this)
                        .navigate(R.id.action_EmotionFragment_to_SummaryFragment)
        );

        binding.buttonEditEmotions.setOnClickListener(v ->
                NavHostFragment.findNavController(EmotionFragment.this)
                        .navigate(R.id.action_EmotionFragment_to_EditorFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void updateSelection(MaterialButton selected,
                                 List<MaterialButton> buttons,
                                 float defaultElevation,
                                 float selectedElevation) {
        for (MaterialButton button : buttons) {
            boolean isSelected = button == selected;
            float targetScale = isSelected ? 1.05f : 1.0f;
            button.animate()
                    .scaleX(targetScale)
                    .scaleY(targetScale)
                    .setDuration(120)
                    .start();
            button.setElevation(isSelected ? selectedElevation : defaultElevation);
        }
    }

    private float dpToPx(float dp) {
        return dp * requireContext().getResources().getDisplayMetrics().density;
    }
}