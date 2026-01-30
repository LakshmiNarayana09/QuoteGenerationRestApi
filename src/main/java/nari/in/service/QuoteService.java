package nari.in.service;

import nari.in.dto.QuoteResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class QuoteService {

    private static final String QUOTE_API =
            "https://zenquotes.io/api/random";

    @Autowired
    private WebClient webClient;

    public QuoteResponseDto getRandomQuote() {
        List<QuoteResponseDto> quotes = webClient
                .get()
                .uri(QUOTE_API)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<QuoteResponseDto>>() {})
                .block();

        return quotes.get(0);
    }

}
