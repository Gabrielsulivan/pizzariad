package com.itb.inf2dm.pizzariad.controller;




import model.entity.Produto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/produto")
public class ProdutoController {

  List<Produto> Produtos = new ArrayList<Produto>();

  @GetMapping
    public List<Produto> FindAll() {
    
      Produto p1 = new Produto();
      p1.setDescricao("pizza de calabresa ceboluda");
      p1.setNome("pizza de calabresa");
      p1.setValorVenda(49.99);

      Produto p2 = new Produto();
      p2.setDescricao("pizza de queijo queijuda");
      p2.setNome("pizza de queijo");
      p2.setValorVenda(49.99);

      Produtos.add(p1);
      Produtos.add(p2);
      return Produtos;


  }

}

