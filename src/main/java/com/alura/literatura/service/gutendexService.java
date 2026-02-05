package com.alura.literalura.service;

import com.alura.literalura.dto.RespuestaGutendex;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GutendexService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String URL = "https://gutendex.com/books/?search=";

    public RespuestaGutendex buscarLibro(String titulo) {
        return restTemplate.getForObject(URL + titulo.replace(" ", "%20"), RespuestaGutendex.class);
    }
}
