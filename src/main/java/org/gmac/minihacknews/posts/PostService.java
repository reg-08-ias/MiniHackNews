package org.gmac.minihacknews.posts;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

    @Autowired
    PostRepository repository;

    public List<Post> getContentForPost() {
        try {
            List<Post> contentResults = repository.findAll();
            return contentResults;
        } catch (Exception e) {
            String failure = e.getMessage();
            String errMsg = e.toString();
            return new ArrayList<>();
        }
    }
}
