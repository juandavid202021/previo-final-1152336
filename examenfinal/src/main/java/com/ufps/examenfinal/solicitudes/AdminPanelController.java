package com.ufps.examenfinal.solicitudes;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/solicitudes")
@PreAuthorize("hasRole('ADMIN')")
public class AdminPanelController {

    private final SolicitudService solicitudService;

    public AdminPanelController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @GetMapping("/panel")
    public String panel(Model model) {
        model.addAttribute("solicitudes",  solicitudService.getAll());
        model.addAttribute("total",        solicitudService.countTotal());
        model.addAttribute("pendientes",   solicitudService.countPendientes());
        model.addAttribute("aprobadas",    solicitudService.countAprobadas());
        model.addAttribute("rechazadas",   solicitudService.countRechazadas());
        return "admin/panel-solicitudes";
    }
}
