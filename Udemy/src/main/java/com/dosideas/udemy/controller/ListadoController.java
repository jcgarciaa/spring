package com.dosideas.udemy.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dosideas.udemy.domain.VideoJuego;
import com.dosideas.udemy.service.VideoJuegoService;

@Controller
public class ListadoController {
    private final VideoJuegoService videoJuegoService;

    public ListadoController(VideoJuegoService videoJuegoService) {
        this.videoJuegoService = videoJuegoService;
    }

    @RequestMapping("/")
    public String listarVideojuegos(Model model) {
        List<VideoJuego> destacados = videoJuegoService.buscarDestacados();
        model.addAttribute("videojuegos", destacados);
        return "listado";
    }
}
