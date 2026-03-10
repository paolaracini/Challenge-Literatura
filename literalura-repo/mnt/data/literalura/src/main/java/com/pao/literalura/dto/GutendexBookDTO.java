package com.pao.literalura.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.List;

public record GutendexBookDTO(
        Integer id,
        String title,
        List<GutendexAuthorDTO> authors,
        List<String> languages,
        @JsonAlias("download_count") Integer downloadCount
) {
}
