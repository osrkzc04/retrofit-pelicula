package com.example.cineplus;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface CineApiService {

    @GET("api/api-cine.php")
    Call<List<PeliculaApi>> obtenerPeliculas();

    @FormUrlEncoded
    @POST("api/api-cine.php")
    Call<Void> guardarPelicula(
            @Field("pelicula") String pelicula,
            @Field("dia") String dia,
            @Field("hora") String hora,
            @Field("usuario") String usuario
    );
}
