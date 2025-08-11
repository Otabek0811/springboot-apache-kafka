package com.kafka.producer.controller;


import com.kafka.producer.stream.WebkimediaStream;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/webclient")
public class WebClientController {

    private final WebkimediaStream webkimediaStream;

    @GetMapping("/stream")
    public String consumeStream() {
        webkimediaStream.consumeSteamAndPublish();
        return "start streaming...";
    }
}
