package org.userproduit.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Structure standard de réponse en cas d'erreur de l'API")
public class ErrorResponse {

    @Schema(description = "Horodatage de survenue de l'erreur", example = "2026-11-25T20:30:00")
    private LocalDateTime timestamp;

    @Schema(description = "Code de statut HTTP", example = "404")
    private int status;

    @Schema(description = "Libellé standard de l'erreur HTTP", example = "Not Found")
    private String error;

    @Schema(description = "Message détaillé expliquant la cause de l'erreur", example = "Utilisateur introuvable avec l'identifiant : 3")
    private String message;

    @Schema(description = "URI de la requête ayant provoqué l'erreur", example = "/utilisateurs/3")
    private String path;
}
