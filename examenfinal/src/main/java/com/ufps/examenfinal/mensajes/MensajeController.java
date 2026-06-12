package com.ufps.examenfinal.mensajes;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {

    private final MensajeService mensajeService;

    public MensajeController(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }

    // POST /api/mensajes → 201
    @PostMapping
    public ResponseEntity<Mensaje> enviar(
            @Valid @RequestBody MensajeDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mensajeService.enviarMensaje(dto, userDetails.getUsername()));
    }

    // GET /api/mensajes/bandeja-entrada → 200
    @GetMapping("/bandeja-entrada")
    public ResponseEntity<List<Mensaje>> bandejaEntrada(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(mensajeService.getBandejaEntrada(userDetails.getUsername()));
    }

    // GET /api/mensajes/enviados → 200
    @GetMapping("/enviados")
    public ResponseEntity<List<Mensaje>> enviados(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(mensajeService.getMensajesEnviados(userDetails.getUsername()));
    }

    // PUT /api/mensajes/{id}/leer → 200 o 404
    @PutMapping("/{id}/leer")
    public ResponseEntity<Mensaje> marcarLeido(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(mensajeService.marcarLeido(id, userDetails.getUsername()));
    }

    // GET /api/mensajes/no-leidos/count → {"count": N}
    @GetMapping("/no-leidos/count")
    public ResponseEntity<Map<String, Long>> countNoLeidos(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(Map.of("count",
                mensajeService.countNoLeidos(userDetails.getUsername())));
    }
}
