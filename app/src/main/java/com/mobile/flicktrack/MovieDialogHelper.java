package com.mobile.flicktrack;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

public class MovieDialogHelper {

    public static void showAddMovieDialog(Context context, MovieDBHelper dbHelper, Runnable onMovieAdded) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Add New Movie");

        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_add_movie, null);
        EditText movieNameInput = dialogView.findViewById(R.id.movieNameInput);
        EditText movieNoteInput = dialogView.findViewById(R.id.movieNoteInput);

        builder.setView(dialogView);

        builder.setPositiveButton("Confirm", (dialog, which) -> {
            String name = movieNameInput.getText().toString().trim();
            String note = movieNoteInput.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(context, "Movie name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.addMovie(new Movie(name, note));
            if (onMovieAdded != null) onMovieAdded.run();
            Toast.makeText(context, "Movie added!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}
