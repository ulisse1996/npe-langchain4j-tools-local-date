package com.github.ulisse1996;

import io.smallrye.mutiny.Multi;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/hello")
public class ExampleResource {

    private final AiService aiService;

    public ExampleResource(AiService aiService) {
        this.aiService = aiService;
    }

    @GET
    public Multi<String> hello() {
        return this.aiService.chat("Message");
    }
}
