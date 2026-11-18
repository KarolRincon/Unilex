package com.unilex.app.Unilex.reactive;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/reactive")
public class ProcesoWebFluxController {

    @Autowired
    private ProcesoWebFluxService webFluxService;

    // Endpoint Mono
    @GetMapping("/bienvenida/{usuario}")
    public Mono<String> bienvenida(@PathVariable String usuario) {
        return webFluxService.obtenerBienvenidaAbogado(usuario);
    }

    // Endpoint SSE (Server-Sent Events) con text/event-stream obligatorio
    @GetMapping(value = "/eventos", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> eventosStreaming() {
        return webFluxService.transmitirEstadoProcesos();
    }

    // Endpoint WebClient
    @GetMapping("/externo")
    public Mono<String> consultarExterno() {
        return webFluxService.consultarDatosExternos();
    }
}