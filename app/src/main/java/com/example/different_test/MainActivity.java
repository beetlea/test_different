package com.example.different_test;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.different_test.data.TestsData;
import com.example.different_test.databinding.ActivityMainBinding;
import com.example.different_test.models.Test;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private List<Test> tests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        tests = TestsData.getAllTests();

        RecyclerView recyclerView = binding.recyclerViewTests;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        TestsAdapter adapter = new TestsAdapter(tests, this);
        recyclerView.setAdapter(adapter);

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Психотесты");
        }
    }
}