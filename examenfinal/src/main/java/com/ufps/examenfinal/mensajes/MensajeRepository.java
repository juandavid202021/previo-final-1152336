package com.ufps.examenfinal.mensajes;

import com.ufps.examenfinal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {
    List<Mensaje> findByReceptor(User receptor);
    List<Mensaje> findByEmisor(User emisor);
    long countByReceptorAndLeidoFalse(User receptor);
}
