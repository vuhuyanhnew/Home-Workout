package com.example.myapplication;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ExerciseListActivity extends AppCompatActivity {

    private RecyclerView recyclerExercises;
    private ExerciseListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exercise_list);

        recyclerExercises = findViewById(R.id.recycler_exercises);
        View btnStart = findViewById(R.id.btn_start);
        View btnBack = findViewById(R.id.btn_back);


        // hardcode danh sách bài tập
        List<Exercise> exercises = new ArrayList<>();
        exercises.add(new Exercise("JUMPING JACKS", "00:20", R.drawable.exercise_jumping_jacks));
        exercises.add(new Exercise("INCLINE PUSH-UPS", "x6", R.drawable.exercise_incline_pushups));
        exercises.add(new Exercise("KNEE PUSH-UPS", "x4", R.drawable.exercise_knee_pushups));
        exercises.add(new Exercise("PUSH-UPS", "x11", R.drawable.exercise_pushups));
        exercises.add(new Exercise("WIDE ARM PUSH-UPS", "x10", R.drawable.exercise_wide_arm_pushups));

        adapter = new ExerciseListAdapter(exercises, new ExerciseListAdapter.OnExerciseClickListener() {
            @Override
            public void onPlayClick(Exercise exercise) {
                Toast.makeText(
                        ExerciseListActivity.this,
                        "Starting: " + exercise.getName(),
                        Toast.LENGTH_SHORT
                ).show();


            }
        });

        recyclerExercises.setLayoutManager(new LinearLayoutManager(this));
        recyclerExercises.setAdapter(adapter);

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, WorkoutActivity    .class);
            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> finish());
    }
}