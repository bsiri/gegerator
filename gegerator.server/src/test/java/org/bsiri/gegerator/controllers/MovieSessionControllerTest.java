package org.bsiri.gegerator.controllers;

import org.bsiri.gegerator.services.MovieSessionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@WebFluxTest(controllers = MovieSessionController.class)
public class MovieSessionControllerTest {

    @MockitoBean
    private MovieSessionService service;

    @Autowired
    private WebTestClient client;

    /*
     * The festival runs from Wednesday to Sunday. That rule is enforced by the entity itself, thus it
     * depends on how Jackson creates the entity: this test makes sure that it cannot be bypassed.
     */
    @Test
    public void shouldRefuseSessionOutsideOfTheFestival(){
        client.post().uri("/api/movie-sessions")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                    {"movieId": 1, "theater": "CASINO", "day": "MONDAY", "startTime": "10:00", "rating": "DEFAULT"}
                    """)
                .exchange()
                .expectStatus()
                    .value(status -> assertTrue(HttpStatusCode.valueOf(status).isError()));

        verify(service, never()).save(any());
    }

}
