package com.example.a27100306_assignment1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.a27100306_assignment1.adapter.SummaryAdapter;
import com.example.a27100306_assignment1.databinding.FragmentSummaryBinding;
import com.example.a27100306_assignment1.manager.EmotionManager;
import com.example.a27100306_assignment1.model.Emotion;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

// Shows daily summary counts and percentages.
public class SummaryFragment extends Fragment {

    private FragmentSummaryBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSummaryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Map<Emotion, Integer> counts = EmotionManager.getInstance().getDailyCounts(new Date());
        int total = 0;
        for (int count : counts.values()) {
            total += count;
        }

        List<SummaryAdapter.SummaryItem> items = new ArrayList<>();
        for (Map.Entry<Emotion, Integer> entry : counts.entrySet()) {
            int count = entry.getValue();
            double percent = total == 0 ? 0.0 : (count * 100.0) / total;
            items.add(new SummaryAdapter.SummaryItem(entry.getKey(), count, percent));
        }

        binding.recyclerSummary.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerSummary.setAdapter(new SummaryAdapter(items));

        boolean isEmpty = items.isEmpty();
        binding.textEmptySummary.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        binding.recyclerSummary.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
