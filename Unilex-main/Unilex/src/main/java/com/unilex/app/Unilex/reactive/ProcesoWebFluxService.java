package com.unilex.app.Unilex.reactive;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class ProcesoWebFluxService {

    private final WebClient webClient;

    public ProcesoWebFluxService(WebClient.Builder webClientBuilder) {
        // Configuración de WebClient apuntando a una URL base (puede ser un servicio público de prueba o local)
        this.webClient = webClientBuilder.baseUrl("https://jsonplaceholder.typicode.com").build();
    }

    // 1. Endpoint con Mono (Resultado único)
    public Mono<String> obtenerBienvenidaAbogado(String usuario) {
        return Mono.just("Bienvenido al sistema legal reactivo de Unilex, Dr(a). " + usuario + ". Estado del sistema: Óptimo.");
    }

    // 2. Streaming con Flux y SSE (5 eventos progresivos cada 1 segundo)
    public Flux<String> transmitirEstadoProcesos() {
        return Flux.interval(Duration.ofSeconds(1)) // Emite un pulso cada 1 segundo
                .map(i -> {
                    long contador = i + 1;
                    return "Actualización de expediente #" + contador + ": Estado procesal en revisión en el despacho.";
                })
                .take(5); // Limita estrictamente la emisión a 5 eventos y cierra la conexión
    }

    // 3. Consumo con WebClient, timeout y manejo de errores mediante onErrorResume
    public Mono<String> consultarDatosExternos() {
        return this.webClient.get()
                .uri("/todos/1")
                .retrieve()
                .bodyToMono(String.class)
                .timeout(Duration.ofSeconds(3)) // Tiempo de espera máximo
                .onErrorResume(ex -> Mono.just("⚠️ Error de conexión con el servicio externo o timeout alcanzado: " + ex.getMessage()));
    }
}