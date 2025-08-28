package com.mobile.flicktrack;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private Context context;
    private List<Movie> movieList;
    private MovieActionListener listener;

    public interface MovieActionListener {
        void onMarkWatched(Movie movie);
        void onFavoriteToggle(Movie movie);
    }

    public MovieAdapter(Context context, List<Movie> movieList, MovieActionListener listener) {
        this.context = context;
        this.movieList = movieList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_movie_card, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.title.setText(movie.getTitle());
        holder.note.setText(movie.getNote());
        holder.btnMarkWatched.setText(movie.isWatched() ? "Watched ✅" : "Mark as Watched ✅");
        holder.btnFavorite.setText(movie.isFavorite() ? "♥ Favorited" : "♡ Add to Favorite");

        holder.btnMarkWatched.setOnClickListener(v -> listener.onMarkWatched(movie));
        holder.btnFavorite.setOnClickListener(v -> listener.onFavoriteToggle(movie));
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        TextView title, note;
        Button btnMarkWatched, btnFavorite;
        ImageView poster;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.movieTitle);
            note = itemView.findViewById(R.id.movieNote);
            btnMarkWatched = itemView.findViewById(R.id.markWatchedBtn);
            btnFavorite = itemView.findViewById(R.id.favoriteBtn);
            poster = itemView.findViewById(R.id.moviePoster);
        }
    }
}
