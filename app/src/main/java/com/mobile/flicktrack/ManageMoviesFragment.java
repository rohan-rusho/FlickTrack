package com.mobile.flicktrack;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.List;

public class ManageMoviesFragment extends Fragment {

    private MovieDBHelper dbHelper;
    private LinearLayout movieListContainer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_manage_movies, container, false);
        movieListContainer = view.findViewById(R.id.movieListContainer);

        dbHelper = new MovieDBHelper(getContext());

        loadUserMovies();

        return view;
    }

    private void loadUserMovies() {
        movieListContainer.removeAllViews();
        List<Movie> userMovies = dbHelper.getUserMovies(); // Add a method to fetch only user-added movies

        for (Movie movie : userMovies) {
            View item = LayoutInflater.from(getContext()).inflate(R.layout.item_manage_movie, null);
            TextView title = item.findViewById(R.id.movieTitle);
            TextView note = item.findViewById(R.id.movieNote);
            Button editBtn = item.findViewById(R.id.editBtn);
            Button deleteBtn = item.findViewById(R.id.deleteBtn);

            title.setText(movie.getTitle());
            note.setText(movie.getNote());

            editBtn.setOnClickListener(v -> showEditDialog(movie));
            deleteBtn.setOnClickListener(v -> {
                dbHelper.deleteMovie(movie.getId());
                loadUserMovies();
                Toast.makeText(getContext(), "Movie deleted", Toast.LENGTH_SHORT).show();
            });

            movieListContainer.addView(item);
        }
    }

    private void showEditDialog(Movie movie) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Edit Movie");

        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_movie, null);
        EditText nameInput = dialogView.findViewById(R.id.movieNameInput);
        EditText noteInput = dialogView.findViewById(R.id.movieNoteInput);

        nameInput.setText(movie.getTitle());
        noteInput.setText(movie.getNote());

        builder.setView(dialogView);
        builder.setPositiveButton("Save", (dialog, which) -> {
            String newName = nameInput.getText().toString().trim();
            String newNote = noteInput.getText().toString().trim();
            if (newName.isEmpty()) {
                Toast.makeText(getContext(), "Movie name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            movie.setTitle(newName);
            movie.setNote(newNote);
            dbHelper.updateMovie(movie);
            loadUserMovies();
            Toast.makeText(getContext(), "Movie updated", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}
