package com.github.ulisse1996;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;

@ApplicationScoped
public class AiTool {

    private final ValidatorService validatorService;

    public AiTool(ValidatorService validatorService) {
        this.validatorService = validatorService;
    }

    @Tool("Generate room request details from user message")
    public RoomRequest extractPaxAndChildrenAndInfants(LocalDate date) {
        return this.validatorService.generateAResponse(date);
    }
}
