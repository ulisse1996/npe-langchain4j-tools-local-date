package com.github.ulisse1996;

import dev.langchain4j.service.SystemMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;

@ApplicationScoped
@RegisterAiService
public interface ValidatorService {

    @SystemMessage("Generate a response")
    RoomRequest generateAResponse(LocalDate localDate);
}
