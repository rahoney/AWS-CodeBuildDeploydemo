package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        // [수정된 부분]: <h1> 태그와 간단한 스타일(인라인 CSS)을 추가
        return "<h1 style=\"color: #1E90FF; font-size: 30px;\">⭐ Hello CI/CD v1!! ⭐</h1>"
                + "<p>이것은 @RestController 가 반환하는 HTML 코드입니다.</p>";
    }
}

