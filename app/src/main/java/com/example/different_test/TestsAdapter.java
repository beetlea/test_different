package com.example.different_test;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.different_test.databinding.TestItemBinding;
import com.example.different_test.models.Test;
import com.example.different_test.ui.QuizActivity;

import java.util.List;

public class TestsAdapter extends RecyclerView.Adapter<TestsAdapter.TestViewHolder> {

    private List<Test> tests;
    private Context context;

    public TestsAdapter(List<Test> tests, Context context) {
        this.tests = tests;
        this.context = context;
    }

    @NonNull
    @Override
    public TestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        TestItemBinding binding = TestItemBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new TestViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TestViewHolder holder, int position) {
        Test test = tests.get(position);
        holder.binding.testTitle.setText(test.getTitle());
        holder.binding.testDescription.setText(test.getDescription());

        holder.binding.getRoot().setOnClickListener(v -> {
            Intent intent = new Intent(context, QuizActivity.class);
            intent.putExtra("test_id", test.getId());
            intent.putExtra("test_title", test.getTitle());
            intent.putExtra("test_description", test.getDescription());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tests.size();
    }

    static class TestViewHolder extends RecyclerView.ViewHolder {
        TestItemBinding binding;

        public TestViewHolder(@NonNull TestItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}