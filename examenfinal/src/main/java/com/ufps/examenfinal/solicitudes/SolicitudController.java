package com.ufps.examenfinal.solicitudes;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    // POST /api/solicitudes → 201
    @PostMapping
    public ResponseEntity<Solicitud> radicar(
            @Valid @RequestBody SolicitudDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(solicitudService.radicar(dto, userDetails.getUsername()));
    }

    // GET /api/solicitudes/mis-solicitudes → 200
    @GetMapping("/mis-solicitudes")
    public ResponseEntity<List<Solicitud>> misSolicitudes(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(solicitudService.getMisSolicitudes(userDetails.getUsername()));
    }

    // GET /api/solicitudes → 200 (solo ADMIN)
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Solicitud>> getAll() {
        return ResponseEntity.ok(solicitudService.getAll());
    }

    // PUT /api/solicitudes/{id}/aprobar?observacion=texto → 200 (solo ADMIN)
    @PutMapping("/{id}/aprobar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Solicitud> aprobar(
            @PathVariable Long id,
            @RequestParam String observacion) {
        return ResponseEntity.ok(solicitudService.aprobar(id, observacion));
    }

    // PUT /api/solicitudes/{id}/rechazar?observacion=texto → 200 (solo ADMIN)
    @PutMapping("/{id}/rechazar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Solicitud> rechazar(
            @PathVariable Long id,
            @RequestParam String observacion) {
        return ResponseEntity.ok(solicitudService.rechazar(id, observacion));
    }
}
