package com.example.cineplus;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetallePeliculaActivity extends AppCompatActivity {

    TextView txtDetalleTitulo, txtDetalleHora, txtDetalleDia, txtDetalleSinopsis;
    ImageView imgDetallePelicula;
    Button btnVolver;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_pelicula);

        txtDetalleTitulo = findViewById(R.id.txtDetalleTitulo);
        txtDetalleHora = findViewById(R.id.txtDetalleHora);
        txtDetalleDia= findViewById(R.id.txtDetalleDia);
        txtDetalleSinopsis = findViewById(R.id.txtDetalleSinopsis);
        imgDetallePelicula = findViewById(R.id.imgDetallePelicula);

        btnVolver = findViewById(R.id.btnVolver);


        String titulo = getIntent().getStringExtra("titulo");
        String hora = getIntent().getStringExtra("hora");
        String dia = getIntent().getStringExtra("dia");
        String sinopsis = getIntent().getStringExtra("sinopsis");

        int imagen = getIntent().getIntExtra("imagen", 0);

        txtDetalleTitulo.setText(titulo);
        txtDetalleDia.setText("Día: " + dia);
        txtDetalleHora.setText("Hora: " + hora);
        txtDetalleSinopsis.setText(sinopsis);
        imgDetallePelicula.setImageResource(imagen);

        btnVolver.setOnClickListener(v -> finish());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}