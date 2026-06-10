package com.example.cineplus;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerPeliculas;
    PeliculaAdapter peliculaAdapter;
    List<Pelicula> listaPeliculas;

    Button btnNuevaPelicula;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerPeliculas = findViewById(R.id.recyclerPeliculas);

        listaPeliculas = new ArrayList<>();

        peliculaAdapter = new PeliculaAdapter(listaPeliculas, this);

        recyclerPeliculas.setLayoutManager(new LinearLayoutManager(this));
        recyclerPeliculas.setAdapter(peliculaAdapter);

        cargarPeliculasDesdeApi();

        btnNuevaPelicula = findViewById(R.id.btnNuevaPelicula);

        btnNuevaPelicula.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    FormularioPeliculaActivity.class
            );

            startActivity(intent);
        });
    }

    private void cargarPeliculasDesdeApi() {
        CineApiService apiService = RetrofitClient
                .getClient()
                .create(CineApiService.class);

        Call<List<PeliculaApi>> call = apiService.obtenerPeliculas();

        call.enqueue(new Callback<List<PeliculaApi>>() {
            @Override
            public void onResponse(Call<List<PeliculaApi>> call, Response<List<PeliculaApi>> response) {
                if (response.isSuccessful() && response.body() != null) {

                    listaPeliculas.clear();

                    for (PeliculaApi item : response.body()) {
                        Pelicula pelicula = new Pelicula(
                                item.getPelicula(),
                                item.getHora(),
                                item.getDia(),
                                "Lorem ipsum dolor sit amet consectetur adipiscing elit, porta viverra metus habitasse varius pellentesque aptent, velit tortor ridiculus integer aliquam mus. Dui penatibus ut velit quis posuere tempor orci himenaeos, hendrerit sociis ullamcorper nisi curabitur tempus arcu, pharetra nec ante duis suspendisse turpis vehicula. Sagittis proin vivamus ullamcorper tellus feugiat vitae interdum porta, primis natoque accumsan turpis fermentum a.",
                                R.drawable.ic_launcher_foreground
                        );

                        listaPeliculas.add(pelicula);
                    }

                    peliculaAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<List<PeliculaApi>> call, Throwable t) {
                Log.e("API_CINE", "Error al cargar películas", t);
            }
        });
    }
}