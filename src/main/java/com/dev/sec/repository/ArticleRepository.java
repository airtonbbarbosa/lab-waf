package com.dev.sec.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dev.sec.entity.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {

}
