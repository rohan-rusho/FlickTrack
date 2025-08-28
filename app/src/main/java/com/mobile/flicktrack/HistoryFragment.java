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

public class HistoryFragment extends Fragment {

    private RecyclerView recyclerView;
    private LinearLayout emptyView;
    private MovieDBHelper dbHelper;
    private List<Movie> watchedList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewHistory);
        emptyView = view.findViewById(R.id.emptyIllustration);

        dbHelper = new MovieDBHelper(getContext());
        watchedList = dbHelper.getAllMovies();
        watchedList.removeIf(movie -> !movie.isWatched());

        if (watchedList.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(new MovieAdapter(getContext(), watchedList, new MovieAdapter.MovieActionListener() {
                @Override
                public void onMarkWatched(Movie movie) {
                    movie.setWatched(!movie.isWatched());
                    dbHelper.updateMovie(movie);
                    watchedList.removeIf(m -> !m.isWatched());
                    recyclerView.getAdapter().notifyDataSetChanged();
                    if (watchedList.isEmpty()) emptyView.setVisibility(View.VISIBLE);
                }

                @Override
                public void onFavoriteToggle(Movie movie) {
                    movie.setFavorite(!movie.isFavorite());
                    dbHelper.updateMovie(movie);
                }
            }));
        }

        return view;
    }
}
