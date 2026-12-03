package com.example.a27100306_assignment1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.a27100306_assignment1.adapter.LogAdapter;
import com.example.a27100306_assignment1.databinding.FragmentLogListBinding;
import com.example.a27100306_assignment1.manager.EmotionManager;
import com.example.a27100306_assignment1.model.EmotionLog;

import java.util.List;

// Displays the list of all emotion logs.
public class LogListFragment extends Fragment {

    private FragmentLogListBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentLogListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<EmotionLog> logs = EmotionManager.getInstance().getAllLogs();
        binding.recyclerLogs.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerLogs.setAdapter(new LogAdapter(logs));

        boolean isEmpty = logs.isEmpty();
        binding.textEmptyLogs.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        binding.recyclerLogs.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
