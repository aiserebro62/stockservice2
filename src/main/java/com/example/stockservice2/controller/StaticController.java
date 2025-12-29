package com.example.stockservice2.controller;



import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
public class StaticController {

//    @GetMapping(value = "/openapi.yml", produces = "application/x-yml")
//    public ResponseEntity<String> getOpenApiYaml() throws IOException {
//        ClassPathResource resource = new ClassPathResource("static/openapi.yml");
//        String content = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
//        return ResponseEntity.ok(content);
//    }

    @GetMapping(value = "/api-docs.html", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getApiDocsHtml() throws IOException {
        ClassPathResource resource = new ClassPathResource("static/api-docs.html");
        String content = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
        return ResponseEntity.ok(content);
    }

}
