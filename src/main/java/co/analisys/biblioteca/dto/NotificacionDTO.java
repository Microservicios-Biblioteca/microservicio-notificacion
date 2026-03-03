package co.analisys.biblioteca.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Objeto de transferencia para enviar notificaciones")
public class NotificacionDTO {

    @Schema(description = "ID del usuario destinatario de la notificación", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private String usuarioId;

    @Schema(description = "Contenido del mensaje de la notificación", example = "Libro prestado: 1", requiredMode = Schema.RequiredMode.REQUIRED)
    private String mensaje;
}
