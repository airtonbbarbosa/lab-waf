package com.dev.sec.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.dev.sec.dto.ArticleRequest;
import com.dev.sec.dto.ArticleResponse;
import com.dev.sec.service.ArticleService;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }


    //Listar todos os artigos
    @Operation(summary = "Listar artigos publicados")
    @GetMapping("/inicio")
    public ResponseEntity<List<ArticleResponse>> findAll() {
        return ResponseEntity.ok(articleService.findAll());
    }


    //Listar por ID
    @Operation(summary = "Consultar artigo por ID")
    @GetMapping("/artigo/{id}")
    public ResponseEntity<ArticleResponse> findById (
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(articleService.findById(id));
    }


    //Criar artigo
    @Operation(summary = "Criar artigo")
    @SecurityRequirement(name = "bearerAuth")
    @PostMapping("/artigo")
    public ResponseEntity<ArticleResponse> create(
            @Valid @RequestBody ArticleRequest request
    ) {

        ArticleResponse article = articleService.create(request);

        URI location = URI.create("/artigo/" + article.id());

        return ResponseEntity.created(location).body(article);
    }


    //Atualizar artigo
    @Operation(summary = "Atualizar artigo")
    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/artigo/{id}")
    public ResponseEntity<ArticleResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ArticleRequest request
    ) {

        return ResponseEntity.ok(
                articleService.update(id, request)
        );
    }


    // Excluir artigo
    @Operation(summary = "Excluir artigo")
    @SecurityRequirement(name = "bearerAuth")
    @DeleteMapping("/artigo/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        articleService.delete(id);

        return ResponseEntity.noContent().build();
    }

}
