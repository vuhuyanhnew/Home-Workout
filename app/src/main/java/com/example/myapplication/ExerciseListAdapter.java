package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExerciseListAdapter extends RecyclerView.Adapter<ExerciseListAdapter.ExerciseViewHolder> {

    private List<Exercise> exercises;
    private OnExerciseClickListener listener;

    public interface OnExerciseClickListener {
        void onPlayClick(Exercise exercise);
    }

    public ExerciseListAdapter(List<Exercise> exercises, OnExerciseClickListener listener) {
        this.exercises = exercises;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ExerciseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.exercise_item, parent, false);
        return new ExerciseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExerciseViewHolder holder, int position) {
        Exercise exercise = exercises.get(position);
        holder.bind(exercise, listener);
    }

    @Override
    public int getItemCount() {
        return exercises.size();
    }

    public static class ExerciseViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivThumbnail;
        private TextView tvName;
        private TextView tvDuration;
        private ImageView btnPlay;

        public ExerciseViewHolder(@NonNull View itemView) {
            super(itemView);
            ivThumbnail = itemView.findViewById(R.id.iv_exercise_thumbnail);
            tvName = itemView.findViewById(R.id.tv_exercise_name);
            tvDuration = itemView.findViewById(R.id.tv_exercise_duration);
            btnPlay = itemView.findViewById(R.id.btn_play);
        }

        public void bind(Exercise exercise, OnExerciseClickListener listener) {
            tvName.setText(exercise.getName());
            tvDuration.setText(exercise.getDuration());
            ivThumbnail.setImageResource(exercise.getThumbnailResId());

            btnPlay.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onPlayClick(exercise);
                }
            });
        }
    }
}