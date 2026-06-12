package com.ufps.examenfinal.solicitudes;

import com.ufps.examenfinal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {
    List<Solicitud> findBySolicitante(User solicitante);
    long countByEstado(Solicitud.EstadoSolicitud estado);
}
