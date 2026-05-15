package com.scode.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ControllerAPI {

    private final OllamaChatModel ollamaChatModel;


    @GetMapping("/chat")
    public String call(@RequestParam(name = "ask", required = false, defaultValue = "which model is it") String ask) {
        return ollamaChatModel.call(ask);
    }
}
