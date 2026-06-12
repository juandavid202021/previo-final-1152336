package com.ufps.examenfinal.mensajes;

import com.ufps.examenfinal.model.User;
import com.ufps.examenfinal.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MensajeService {

    private final MensajeRepository mensajeRepository;
    private final UserRepository userRepository;

    public MensajeService(MensajeRepository mensajeRepository, UserRepository userRepository) {
        this.mensajeRepository = mensajeRepository;
        this.userRepository = userRepository;
    }

    public Mensaje enviarMensaje(MensajeDTO dto, String usernameEmisor) {
        User emisor = userRepository.findByUsername(usernameEmisor)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Emisor no encontrado"));
        User receptor = userRepository.findByUsername(dto.getUsernameReceptor())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Receptor no encontrado"));

        Mensaje m = new Mensaje();
        m.setEmisor(emisor);
        m.setReceptor(receptor);
        m.setAsunto(dto.getAsunto());
        m.setContenido(dto.getContenido());
        return mensajeRepository.save(m);
    }

    public List<Mensaje> getBandejaEntrada(String username) {
        User receptor = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return mensajeRepository.findByReceptor(receptor);
    }

    public List<Mensaje> getMensajesEnviados(String username) {
        User emisor = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return mensajeRepository.findByEmisor(emisor);
    }

    public Mensaje marcarLeido(Long id, String username) {
        Mensaje m = mensajeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mensaje no encontrado"));
        if (!m.getReceptor().getUsername().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes marcar mensajes ajenos");
        }
        m.setLeido(true);
        return mensajeRepository.save(m);
    }

    public long countNoLeidos(String username) {
        User receptor = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return mensajeRepository.countByReceptorAndLeidoFalse(receptor);
    }
}
