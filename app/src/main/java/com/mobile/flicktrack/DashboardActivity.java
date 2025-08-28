package com.mobile.flicktrack;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class DashboardActivity extends Fragment {

    private ImageView moviePoster;
    private TextView movieTitle, movieNote;
    private Button markWatchedBtn, favoriteBtn, nextBtn, previousBtn;
    private View cardContainer;
    private FloatingActionButton addMovieFab;

    private MovieDBHelper dbHelper;
    private List<Movie> movieList;
    private int currentIndex = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        moviePoster = view.findViewById(R.id.moviePoster);
        movieTitle = view.findViewById(R.id.movieTitle);
        movieNote = view.findViewById(R.id.movieNote);
        markWatchedBtn = view.findViewById(R.id.markWatchedBtn);
        favoriteBtn = view.findViewById(R.id.favoriteBtn);
        nextBtn = view.findViewById(R.id.nextBtn);
        previousBtn = view.findViewById(R.id.previousBtn);
        cardContainer = view.findViewById(R.id.cardContainer);
        addMovieFab = view.findViewById(R.id.addMovieFab);

        dbHelper = new MovieDBHelper(getContext());
        movieList = dbHelper.getAllMovies();

        if (movieList.isEmpty()) {
            dbHelper.addSampleMovies(getContext());
            movieList = dbHelper.getAllMovies();
        }

        updateMovieCard();

        markWatchedBtn.setOnClickListener(v -> toggleWatched());
        favoriteBtn.setOnClickListener(v -> toggleFavorite());
        nextBtn.setOnClickListener(v -> slideToNext());
        previousBtn.setOnClickListener(v -> slideToPrevious());

        addMovieFab.setOnClickListener(v ->
                MovieDialogHelper.showAddMovieDialog(getContext(), dbHelper, () -> {
                    movieList = dbHelper.getAllMovies();
                    currentIndex = movieList.size() - 1;
                    updateMovieCard();
                })
        );

        return view;
    }

    private void toggleWatched() {
        Movie movie = movieList.get(currentIndex);
        movie.setWatched(!movie.isWatched());
        dbHelper.updateMovie(movie);
        updateMovieCard();
        Toast.makeText(getContext(), "Movie updated!", Toast.LENGTH_SHORT).show();
    }

    private void toggleFavorite() {
        Movie movie = movieList.get(currentIndex);
        movie.setFavorite(!movie.isFavorite());
        dbHelper.updateMovie(movie);
        updateMovieCard();
        Toast.makeText(getContext(), movie.isFavorite() ? "Added to Favorites" : "Removed from Favorites", Toast.LENGTH_SHORT).show();
    }

    private void slideToNext() {
        if (currentIndex >= movieList.size() - 1) return;

        final Movie oldMovie = movieList.get(currentIndex);
        currentIndex++;
        final Movie newMovie = movieList.get(currentIndex);

        // Animate old card to left
        cardContainer.animate()
                .translationX(-cardContainer.getWidth())
                .setDuration(300)
                .withEndAction(() -> {
                    updateMovieCard(); // Update data to new movie
                    cardContainer.setTranslationX(cardContainer.getWidth());
                    // Animate new card from right to center
                    cardContainer.animate()
                            .translationX(0)
                            .setDuration(300)
                            .start();
                }).start();
    }

    private void slideToPrevious() {
        if (currentIndex <= 0) return;

        final Movie oldMovie = movieList.get(currentIndex);
        currentIndex--;
        final Movie newMovie = movieList.get(currentIndex);

        // Animate old card to right
        cardContainer.animate()
                .translationX(cardContainer.getWidth())
                .setDuration(300)
                .withEndAction(() -> {
                    updateMovieCard(); // Update data to new movie
                    cardContainer.setTranslationX(-cardContainer.getWidth());
                    // Animate new card from left to center
                    cardContainer.animate()
                            .translationX(0)
                            .setDuration(300)
                            .start();
                }).start();
    }


    private void animateCard(boolean toLeft) {
        float fromX = 0f;
        float toX = toLeft ? -cardContainer.getWidth() : cardContainer.getWidth();
        TranslateAnimation anim = new TranslateAnimation(fromX, toX, 0, 0);
        anim.setDuration(300);
        anim.setFillAfter(false);
        cardContainer.startAnimation(anim);
    }

    private void updateMovieCard() {
        if (movieList.isEmpty()) return;
        Movie movie = movieList.get(currentIndex);
        movieTitle.setText(movie.getTitle());
        movieNote.setText(movie.getNote());
        markWatchedBtn.setText(movie.isWatched() ? "Watched ✅" : "Mark as Watched ✅");
        favoriteBtn.setText(movie.isFavorite() ? "♥ Favorited" : "♡ Add to Favorite");
    }
}
