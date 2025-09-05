package com.book.trade.web.dto;

import com.book.trade.web.HelloController;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

@WebMvcTest(HelloController.class)
class HelloResponseDtoTest {

    @Test
    void 롬복_기능_테스트() throws Exception {
        // given
        String name = "테스터";
        int amount = 10000;

        // when
        HelloResponseDto dto = new HelloResponseDto(name, amount);

        // then
        Assertions.assertThat(dto.name()).isEqualTo(name);
        Assertions.assertThat(dto.amount()).isEqualTo(amount);

    }

}