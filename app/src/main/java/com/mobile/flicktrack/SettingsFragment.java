package com.mobile.flicktrack;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import java.util.List;

public class SettingsFragment extends Fragment {

    private MovieDBHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        dbHelper = new MovieDBHelper(getContext());

        view.findViewById(R.id.addMovieCard).setOnClickListener(v -> showAddMovieDialog());
        view.findViewById(R.id.editMovieCard).setOnClickListener(v -> showEditDeleteDialog());
        view.findViewById(R.id.aboutCard).setOnClickListener(v -> showAboutDialog());

        return view;
    }

    private void showAddMovieDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Add New Movie");

        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_movie, null);
        EditText movieNameInput = dialogView.findViewById(R.id.movieNameInput);
        EditText movieNoteInput = dialogView.findViewById(R.id.movieNoteInput);

        builder.setView(dialogView);

        builder.setPositiveButton("Confirm", (dialog, which) -> {
            String name = movieNameInput.getText().toString().trim();
            String note = movieNoteInput.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(getContext(), "Movie name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            Movie newMovie = new Movie(name, note);
            dbHelper.addMovie(newMovie);
            Toast.makeText(getContext(), "Movie added!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showEditDeleteDialog() {
        List<Movie> userMovies = dbHelper.getAllMovies(); // Only user-added
        if (userMovies.isEmpty()) {
            Toast.makeText(getContext(), "No movies to edit or delete", Toast.LENGTH_SHORT).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Edit/Delete Movies");

        ListView listView = new ListView(getContext());
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_list_item_1,
                userMovies.stream().map(Movie::getTitle).toArray(String[]::new));
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Movie selectedMovie = userMovies.get(position);
            showEditMovieDialog(selectedMovie);
        });

        builder.setView(listView);
        builder.setNegativeButton("Close", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showEditMovieDialog(Movie movie) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Edit Movie");

        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_movie, null);
        EditText movieNameInput = dialogView.findViewById(R.id.movieNameInput);
        EditText movieNoteInput = dialogView.findViewById(R.id.movieNoteInput);

        movieNameInput.setText(movie.getTitle());
        movieNoteInput.setText(movie.getNote());

        builder.setView(dialogView);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String name = movieNameInput.getText().toString().trim();
            String note = movieNoteInput.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(getContext(), "Movie name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            movie.setTitle(name);
            movie.setNote(note);
            dbHelper.updateMovie(movie);
            Toast.makeText(getContext(), "Movie updated!", Toast.LENGTH_SHORT).show();
        });

        builder.setNeutralButton("Delete", (dialog, which) -> {
            dbHelper.deleteMovie(movie.getId());
            Toast.makeText(getContext(), "Movie deleted!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showAboutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("About");
        builder.setMessage("App Name: FlickTrack\nVersion: 1.1");
        builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}
