package co.analisys.biblioteca.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Objeto de transferencia para enviar notificaciones")
public class NotificacionDTO implements java.io.Serializable {

    @Schema(description = "ID del usuario destinatario de la notificación", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private String usuarioId;

    @Schema(description = "Contenido del mensaje de la notificación", example = "Libro prestado: 1", requiredMode = Schema.RequiredMode.REQUIRED)
    private String mensaje;

    public NotificacionDTO() {
    }

    public NotificacionDTO(String usuarioId, String mensaje) {
        this.usuarioId = usuarioId;
        this.mensaje = mensaje;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
