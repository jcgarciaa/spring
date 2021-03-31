package com.dosideas.udemy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dosideas.udemy.domain.VideoJuego;

public interface VideoJuegoRepository extends JpaRepository<VideoJuego, Integer> {
}
