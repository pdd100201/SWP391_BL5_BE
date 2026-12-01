package com.swp391.api.modules.blog.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.blog.dto.response.BlogPage;
import com.swp391.api.modules.blog.dto.response.PostDetailResponse;
import com.swp391.api.modules.blog.dto.response.PostResponse;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/public/posts")
public class PublicPostController {

    @GetMapping public BlogPage<PostResponse> list(@RequestParam(defaultValue="") String search,
    @RequestParam(defaultValue="") String category, @RequestParam(defaultValue="0") int page,
    @RequestParam(defaultValue="9") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/categories") public List<String> categories() {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public PostDetailResponse detail(@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
