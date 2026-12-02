package org.gmac.minihacknews.model;

import java.util.UUID;

public class NewsContent {
    private UUID id;
    private String content;

    public NewsContent(UUID id, String content) {
        this.id = id;
        this.content = content;
    }

    public UUID getId() {
        return this.id;
    }

    public String getContent() {
        return this.content;
    }
}
