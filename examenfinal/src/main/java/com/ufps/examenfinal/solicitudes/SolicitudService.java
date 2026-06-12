package com.ufps.examenfinal.solicitudes;

import com.ufps.examenfinal.model.User;
import com.ufps.examenfinal.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final UserRepository userRepository;

    public SolicitudService(SolicitudRepository solicitudRepository, UserRepository userRepository) {
        this.solicitudRepository = solicitudRepository;
        this.userRepository = userRepository;
    }

    public Solicitud radicar(SolicitudDTO dto, String username) {
        User solicitante = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        Solicitud s = new Solicitud();
        s.setSolicitante(solicitante);
        s.setTipo(dto.getTipo());
        s.setDescripcion(dto.getDescripcion());
        return solicitudRepository.save(s);
    }

    public List<Solicitud> getMisSolicitudes(String username) {
        User u = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return solicitudRepository.findBySolicitante(u);
    }

    public List<Solicitud> getAll() {
        return solicitudRepository.findAll();
    }

    public Solicitud aprobar(Long id, String observacion) {
        Solicitud s = solicitudRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitud no encontrada"));
        s.setEstado(Solicitud.EstadoSolicitud.APROBADA);
        s.setObservacion(observacion);
        s.setFechaResolucion(LocalDateTime.now());
        return solicitudRepository.save(s);
    }

    public Solicitud rechazar(Long id, String observacion) {
        Solicitud s = solicitudRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitud no encontrada"));
        s.setEstado(Solicitud.EstadoSolicitud.RECHAZADA);
        s.setObservacion(observacion);
        s.setFechaResolucion(LocalDateTime.now());
        return solicitudRepository.save(s);
    }

    // Para el panel
    public long countTotal()     { return solicitudRepository.count(); }
    public long countPendientes(){ return solicitudRepository.countByEstado(Solicitud.EstadoSolicitud.PENDIENTE); }
    public long countAprobadas() { return solicitudRepository.countByEstado(Solicitud.EstadoSolicitud.APROBADA); }
    public long countRechazadas(){ return solicitudRepository.countByEstado(Solicitud.EstadoSolicitud.RECHAZADA); }
}
