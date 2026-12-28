package com.dev.sec.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.dev.sec.dto.ArticleRequest;
import com.dev.sec.dto.ArticleResponse;
import com.dev.sec.entity.Article;
import com.dev.sec.repository.ArticleRepository;


@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    // Listar todos os artigos
    @Transactional(readOnly = true)
    public List<ArticleResponse> findAll() {

        return articleRepository
                .findAll(Sort.by(Article::getCreatedAt).descending())
                .stream()
                .map(ArticleResponse::fromEntity)
                .toList();
    }

    // Buscar artigo por ID
    @Transactional(readOnly = true)
    public ArticleResponse findById(Long id) {

        Article article = getArticle(id);

        return ArticleResponse.fromEntity(article);
    }

    // Criar artigo
    @Transactional
    public ArticleResponse create(ArticleRequest request) {

        Article article = new Article(
                request.title(),
                request.content());

        Article savedArticle = articleRepository.save(article);

        return ArticleResponse.fromEntity(savedArticle);
    }

    // Atualizar artigo
    @Transactional
    public ArticleResponse update(Long id, ArticleRequest request) {

        Article article = getArticle(id);

        article.update(
                request.title(),
                request.content());

        Article updatedArticle = articleRepository.save(article);

        return ArticleResponse.fromEntity(updatedArticle);
    }

    // Excluir artigo
    @Transactional
    public void delete(Long id) {

        Article article = getArticle(id);

        articleRepository.delete(article);
    }

    // Centraliza a busca e o tratamento de artigo inexistente
    private Article getArticle(Long id) {

        return articleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Artigo não encontrado"));
    }

}
