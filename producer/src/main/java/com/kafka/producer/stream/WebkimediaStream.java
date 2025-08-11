package com.kafka.producer.stream;

import com.kafka.producer.producer.WikimediaProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@Service
public class WebkimediaStream {

    private final WebClient webClient;

    private final WikimediaProducer wikimediaProducer;


    public WebkimediaStream(WebClient.Builder webClientBuilder, WikimediaProducer wikimediaProducer) {
        this.webClient = webClientBuilder
                .baseUrl("https://stream.wikimedia.org/v2")
                .build()
        ;
        this.wikimediaProducer = wikimediaProducer;
    }

    public void consumeSteamAndPublish() {
        webClient.get()
                .uri("/stream/recentchange")
                .retrieve()
                .bodyToFlux(String.class)
//                .subscribe(log::info);
                .subscribe(message -> wikimediaProducer.send("wikimedia-stream", message));
    }
}
