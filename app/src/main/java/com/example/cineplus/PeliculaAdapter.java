package com.example.cineplus;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.w3c.dom.Text;

import java.util.List;

public class PeliculaAdapter extends RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder> {

    private List<Pelicula> listaPeliculas;
    private Context context;

    public PeliculaAdapter(List<Pelicula> listaPeliculas, Context context) {
        this.listaPeliculas = listaPeliculas;
        this.context = context;
    }

    @NonNull
    @Override
    public PeliculaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pelicula, parent, false);

        return new PeliculaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PeliculaViewHolder holder, int position) {
        Pelicula pelicula = listaPeliculas.get(position);

        holder.txtTituloPelicula.setText(pelicula.getTitulo());
        holder.txtHoraPelicula.setText(pelicula.getHora());
        holder.imgPelicula.setImageResource(pelicula.getImagen());
        holder.txtDiaPelicula.setText(pelicula.getDia());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetallePeliculaActivity.class);

            intent.putExtra("titulo", pelicula.getTitulo());
            intent.putExtra("hora", pelicula.getHora());
            intent.putExtra("dia", pelicula.getDia());
            intent.putExtra("sinopsis", pelicula.getSinopsis());
            intent.putExtra("imagen", pelicula.getImagen());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaPeliculas.size();
    }

    public static class PeliculaViewHolder extends RecyclerView.ViewHolder {

        ImageView imgPelicula;
        TextView txtTituloPelicula;
        TextView txtHoraPelicula;
        TextView txtDiaPelicula;

        public PeliculaViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPelicula = itemView.findViewById(R.id.imgPelicula);
            txtTituloPelicula = itemView.findViewById(R.id.txtTituloPelicula);
            txtHoraPelicula = itemView.findViewById(R.id.txtHoraPelicula);
            txtDiaPelicula = itemView.findViewById(R.id.txtDiaPelicula);
        }
    }
}