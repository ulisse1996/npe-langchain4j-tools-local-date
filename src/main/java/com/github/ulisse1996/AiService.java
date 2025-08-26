package com.github.ulisse1996;

import dev.langchain4j.service.SystemMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkus.arc.Unremovable;
import io.smallrye.mutiny.Multi;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@RegisterAiService(tools = AiTool.class)
@Unremovable
public interface AiService {

    @SystemMessage("Given the following message {message} call simple tool")
    Multi<String> chat(String message);
}
