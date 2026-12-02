package org.gmac.minihacknews.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/posts")
public class ContentController {

    @GetMapping
    public ResponseEntity<String> getPost() {
        return ResponseEntity.ok("Coming soon");
    }
}
