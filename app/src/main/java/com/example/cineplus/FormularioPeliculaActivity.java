package com.example.cineplus;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormularioPeliculaActivity extends AppCompatActivity {

    EditText txtPelicula, txtDia, txtHora;
    Button btnGuardar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario_pelicula);

        txtPelicula = findViewById(R.id.txtPelicula);
        txtDia = findViewById(R.id.txtDia);
        txtHora = findViewById(R.id.txtHora);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnGuardar.setOnClickListener(v -> guardarPelicula());

        btnCancelar.setOnClickListener(v -> finish());
    }

    private void guardarPelicula() {

        String nombrePelicula = txtPelicula.getText().toString().trim();
        String dia = txtDia.getText().toString().trim();
        String hora = txtHora.getText().toString().trim();

        if (nombrePelicula.isEmpty()) {
            txtPelicula.setError("Ingrese el nombre de la película");
            return;
        }

        if (dia.isEmpty()) {
            txtDia.setError("Ingrese el día");
            return;
        }

        if (hora.isEmpty()) {
            txtHora.setError("Ingrese la hora");
            return;
        }


        CineApiService apiService = RetrofitClient
                .getClient()
                .create(CineApiService.class);

        Call<Void> call = apiService.guardarPelicula(
                nombrePelicula,
                dia,
                hora,
                "ogualoto"
        );

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {

                Log.d("TAG", "Codigo " + response.code());
                Log.d("TAG", "Body " + response.body());
                Log.d("TAG", "Error Body " + response.errorBody());
                Log.d("TAG", "Mensaje " + response.message());
                Log.d("TAG", "RAW " + response.raw());
                Log.d("TAG", "Headers " + response.headers());

                switch (response.code()) {

                    case 200:
                        Toast.makeText(
                                FormularioPeliculaActivity.this,
                                "Película guardada correctamente",
                                Toast.LENGTH_SHORT
                        ).show();
                        finish();
                        break;
                    case 400:
                        Toast.makeText(
                                FormularioPeliculaActivity.this,
                                "Solicitud incorrecta. Revise los datos ingresados.",
                                Toast.LENGTH_LONG
                        ).show();
                        break;
                    default:
                        Toast.makeText(
                                FormularioPeliculaActivity.this,
                                "Código HTTP: " + response.code(),
                                Toast.LENGTH_LONG
                        ).show();
                        break;
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(
                        FormularioPeliculaActivity.this,
                        "Error de conexión: " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

}