package co.analisys.biblioteca.controller;

import co.analisys.biblioteca.dto.NotificacionDTO;
import co.analisys.biblioteca.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notificar")
@Tag(name = "Notificaciones", description = "API para el envío de notificaciones a usuarios de la biblioteca")
public class NotificacionController {
    @Autowired
    private NotificacionService notificacionService;

    @Operation(summary = "Enviar notificación", description = "Envía una notificación a un usuario específico. "
            + "Se utiliza para informar sobre préstamos, devoluciones y recordatorios. "
            + "Requiere rol ADMIN, NOTIFICADOR o BIBLIOTECARIO")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notificación enviada exitosamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado - Token JWT requerido"),
            @ApiResponse(responseCode = "403", description = "No autorizado - Se requiere rol ADMIN, NOTIFICADOR o BIBLIOTECARIO")
    })
    @PostMapping
    public void enviarNotificacion(
            @Parameter(description = "Datos de la notificación (usuarioId y mensaje)", required = true) @RequestBody NotificacionDTO notificacion) {
        notificacionService.enviarNotificacion(notificacion);
    }
}