package com.pipe.avi.network;

import com.pipe.avi.model.Ambiente;
import com.pipe.avi.model.Aspirante;
import com.pipe.avi.model.LoginResponse;
import com.pipe.avi.model.LoginRequest;
import com.pipe.avi.model.Programa;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AspirantesApi {

    @GET("aspirantes")
    Call<List<Aspirante>> getAspirantes();

    // 🔹 Obtener perfil usando Token (Como en React)
    @GET("perfilaspirante")
    Call<Aspirante> getPerfil(@Header("Authorization") String token);

    @GET("perfilaspirante/{id}")
    Call<Aspirante> getAspiranteById(@Path("id") int id);

    @POST("registeraspirante")
    Call<Aspirante> registrarAspirante(@Body Aspirante aspirante);

    @POST("loginaspirante")
    Call<LoginResponse> loginAspirante(@Body LoginRequest loginRequest);

    @GET("programas")
    Call<List<Programa>> getProgramas();

    @GET("ambientes")
    Call<List<Ambiente>> getAmbientes();

    @PUT("perfilaspirante")
    Call<Aspirante> editarPerfil(@Body Aspirante aspirante);

    // 🔹 Editar perfil usando PATCH y Token (Como en React)
    @PATCH("perfilaspirante/editar")
    Call<Aspirante> editarPerfilPatch(@Header("Authorization") String token, @Body Aspirante aspirante);
}
