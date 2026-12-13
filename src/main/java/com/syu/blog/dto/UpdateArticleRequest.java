package com.syu.blog.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class UpdateArticleRequest {
    private String title;
    private String content;

    public void update(ArticleResponse articleResponse) {
        this.title = articleResponse.getTitle();
        this.content = articleResponse.getContent();
    }
}
