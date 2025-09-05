package com.book.trade.domain.posts;

import com.book.trade.web.HelloController;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PostsRepositoryTest {

    @Autowired
    PostsRepository postsRepository;

    @AfterEach
    void tearDown() throws Exception {
        postsRepository.deleteAll();
    }

    @Test
    void 게시글저장_불러오기() throws Exception {
        // given
        String title = "테스트 게시글";
        String content = "테스트 콘텐츠";

        postsRepository.save(Posts.builder()
                .title(title).content(content).author("관리자").build());

        // when
        List<Posts> postsList = postsRepository.findAll();

        // then
        Posts posts = postsList.get(0);
        assertThat(posts.getTitle()).isEqualTo(title);
        assertThat(posts.getContent()).isEqualTo(content);
    }

    @Test
    void BaseTimeEntity_등록() throws Exception {
        // given
        LocalDateTime now = LocalDateTime.of(2020, 11, 2, 10, 59);
        postsRepository.save(Posts.builder()
                .title("제목입니다.")
                .content("내용미나ㅓㅇ리ㅏㅓㅁ닝ㄹ")
                .author("관리자")
                .build());

        // when
        List<Posts> postsList = postsRepository.findAll();
        // then

        Posts posts = postsList.get(0);
        System.out.println(">>>> createDate = " + posts.getCreatedDate() + ", modifiedDate = " + posts.getLastModifiedDate());
        assertThat(posts.getCreatedDate()).isAfter(now);
        assertThat(posts.getLastModifiedDate()).isAfter(now);
    }
}