package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.data.FavoritesStore;
import ml.univ.moviefinder.databinding.ActivityFavoritesBinding;
import ml.univ.moviefinder.model.FakeData;
import ml.univ.moviefinder.model.Movie;

public class FavoritesActivity extends AppCompatActivity {

    private ActivityFavoritesBinding binding;
    private MovieAdapter adapter;
    private FavoritesStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        binding = ActivityFavoritesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        store = new FavoritesStore(this);

        adapter = new MovieAdapter(movie -> {
            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra(DetailActivity.EXTRA_IMDB_ID, movie.getImdbId());
            intent.putExtra(DetailActivity.EXTRA_TITLE, movie.getTitle());
            intent.putExtra(DetailActivity.EXTRA_YEAR, movie.getYear());
            startActivity(intent);
        });

        binding.rvFavorites.setLayoutManager(
                new GridLayoutManager(this, getResources().getInteger(R.integer.span_count)));
        binding.rvFavorites.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }

    private void loadFavorites() {
        Set<String> favIds = store.getAll();
        List<Movie> favMovies = new ArrayList<>();
        for (Movie m : FakeData.movies()) {
            if (favIds.contains(m.getImdbId())) {
                favMovies.add(m);
            }
        }
        adapter.setMovies(favMovies);
        binding.tvEmpty.setVisibility(favMovies.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
