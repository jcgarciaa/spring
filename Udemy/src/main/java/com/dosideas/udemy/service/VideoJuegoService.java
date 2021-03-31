package com.dosideas.udemy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dosideas.udemy.VideoJuegoRepository;
import com.dosideas.udemy.domain.VideoJuego;

@Service
public class VideoJuegoService {
    private final VideoJuegoRepository repository;

    public VideoJuegoService(VideoJuegoRepository repository) {
        this.repository = repository;
    }

    public List<VideoJuego> buscarDestacados() {
        return repository.findAll();
    }
}
