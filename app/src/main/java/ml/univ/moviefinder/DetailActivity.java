package ml.univ.moviefinder;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import ml.univ.moviefinder.data.AppDatabase;
import ml.univ.moviefinder.data.FavoriteDao;
import ml.univ.moviefinder.data.MovieRepository;
import ml.univ.moviefinder.databinding.ActivityDetailBinding;
import ml.univ.moviefinder.model.Movie;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";

    private ActivityDetailBinding binding;
    private String imdbId;
    private final MovieRepository repository = new MovieRepository();
    private FavoriteDao dao;
    private Movie currentMovie;      // film reçu de l'API
    private boolean isFavorite;      // état actuel en base

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);
        dao = AppDatabase.get(this).favoriteDao();

        // Libellé du bouton : mis à jour automatiquement à chaque changement de la table
        dao.countById(imdbId).observe(this, count -> {
            isFavorite = count != null && count > 0;
            binding.btnFavorite.setText(isFavorite
                    ? R.string.btn_remove_favorite
                    : R.string.btn_add_favorite);
        });

        binding.btnFavorite.setOnClickListener(v -> {
            if (currentMovie == null) return;   // détail pas encore chargé
            Movie movie = currentMovie;
            if (isFavorite) {
                AppDatabase.IO.execute(() -> dao.delete(movie));
            } else {
                AppDatabase.IO.execute(() -> dao.insert(movie));
            }
        });

        repository.detail(imdbId, new MovieRepository.ResultCallback<Movie>() {
            @Override
            public void onSuccess(Movie movie) {
                currentMovie = movie;
                showMovie(movie);
            }

            @Override
            public void onError(String message) {
                Toast.makeText(DetailActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void showMovie(Movie movie) {
        binding.tvDetailTitle.setText(valueOrDefault(movie.title));
        binding.tvDetailYear.setText(valueOrDefault(movie.year));
        binding.tvGenre.setText(valueOrDefault(movie.genre));
        binding.tvDirector.setText(valueOrDefault(movie.director));
        binding.tvRuntime.setText(valueOrDefault(movie.runtime));
        binding.tvRating.setText(valueOrDefault(movie.imdbRating));
        binding.tvPlot.setText(valueOrDefault(movie.plot));

        String poster = movie.getPoster();
        if (poster == null || poster.equals("N/A")) {
            binding.ivDetailPoster.setImageResource(R.drawable.ic_movie_placeholder);
        } else {
            Glide.with(binding.ivDetailPoster)
                    .load(poster)
                    .placeholder(R.drawable.ic_movie_placeholder)
                    .error(R.drawable.ic_movie_placeholder)
                    .into(binding.ivDetailPoster);
        }
    }

    // Affiche « Non renseigné » au lieu de N/A (déplacé dans MovieFormatter à la séance 5)
    private String valueOrDefault(String value) {
        if (value == null || value.trim().isEmpty() || value.equalsIgnoreCase("N/A")) {
            return "Non renseigné";
        }
        return value.trim();
    }
}