package com.itb.inf2dm.pizzariad.controller;

import model.entity.Categoria;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaController {

    List<Categoria> Categoria = new ArrayList<>();

    @GetMapping
    public List<Categoria> FindAll() {

        Categoria d1 = new Categoria();
        d1.setDescricao("o tamanho da pizza");
        d1.setNome("tamanho");


        Categoria d2 = new Categoria();
        d2.setDescricao("a borda da pizza");
        d2.setNome("borda");

        Categoria d3 = new Categoria();
        d3.setDescricao("o sabor da pizza");
        d3.setNome("sabor");

        Categoria.add(d1);
        Categoria.add(d2);
        Categoria.add(d3);
        return Categoria;


    }
}

