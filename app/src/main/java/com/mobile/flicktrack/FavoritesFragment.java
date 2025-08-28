package com.mobile.flicktrack;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FavoritesFragment extends Fragment {

    private RecyclerView recyclerView;
    private LinearLayout emptyView;
    private MovieDBHelper dbHelper;
    private List<Movie> favoritesList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favourites, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewFavourites);
        emptyView = view.findViewById(R.id.emptyFavourites);

        dbHelper = new MovieDBHelper(getContext());
        favoritesList = dbHelper.getAllMovies();
        favoritesList.removeIf(movie -> !movie.isFavorite());

        if (favoritesList.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(new MovieAdapter(getContext(), favoritesList, new MovieAdapter.MovieActionListener() {
                @Override
                public void onMarkWatched(Movie movie) {
                    movie.setWatched(!movie.isWatched());
                    dbHelper.updateMovie(movie);
                    recyclerView.getAdapter().notifyDataSetChanged();
                }

                @Override
                public void onFavoriteToggle(Movie movie) {
                    movie.setFavorite(!movie.isFavorite());
                    dbHelper.updateMovie(movie);
                    favoritesList.removeIf(m -> !m.isFavorite());
                    recyclerView.getAdapter().notifyDataSetChanged();
                    if (favoritesList.isEmpty()) emptyView.setVisibility(View.VISIBLE);
                }
            }));
        }

        return view;
    }
}
