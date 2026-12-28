package com.dev.sec.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ArticleRequest(

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 255, message = "O título deve ter no máximo 255 caracteres") 
        String title,

        @NotBlank(message = "O conteúdo é obrigatório")
        String content

) {
}
