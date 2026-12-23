package org.bsiri.gegerator.controllers;

import org.bsiri.gegerator.domain.OtherActivity;
import org.bsiri.gegerator.services.OtherActivityService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@WebFluxTest(controllers = OtherActivityController.class)
public class OtherActivityControllerTest {

    @MockitoBean
    private OtherActivityService service;

    @Autowired
    private WebTestClient client;

    /*
     * A null id means "to be created". It used to be converted to 0, which was then handled as
     * the update of a non-existing activity: the response was a success, but nothing was saved.
     */
    @Test
    public void shouldCreateActivityWithNullId(){
        client.post().uri("/api/other-activities")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                    {"id": null, "day": "FRIDAY", "startTime": "12:00", "endTime": "13:00", "description": "Lunch", "rating": "DEFAULT"}
                    """)
                .exchange()
                .expectStatus()
                    .isCreated();

        ArgumentCaptor<OtherActivity> activity = ArgumentCaptor.forClass(OtherActivity.class);
        verify(service).save(activity.capture());
        assertNull(activity.getValue().id());
    }

    /* See the same test in MovieSessionControllerTest */
    @Test
    public void shouldRefuseActivityOutsideOfTheFestival(){
        client.post().uri("/api/other-activities")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                    {"day": "MONDAY", "startTime": "12:00", "endTime": "13:00", "description": "Lunch", "rating": "DEFAULT"}
                    """)
                .exchange()
                .expectStatus()
                    .value(status -> assertTrue(HttpStatusCode.valueOf(status).isError()));

        verify(service, never()).save(any());
    }

}
