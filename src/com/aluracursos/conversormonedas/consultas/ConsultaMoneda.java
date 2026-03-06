package com.aluracursos.conversormonedas.consultas;

import com.aluracursos.conversormonedas.modelo.Moneda;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoneda
{
    public Moneda buscaMoneda()
    {
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/719534eb8b64047be47221f4/latest/USD/");

        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try
        {
            HttpResponse<String> respuesta = cliente
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(respuesta.body(), Moneda.class);
        }
        catch (Exception e)
        {
            throw new RuntimeException("No encontré moneda");
        }
    }
}
