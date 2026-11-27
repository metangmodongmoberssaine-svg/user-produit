package org.userproduit.entity;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Rôle de l'utilisateur dans l'application")
public enum Role {
    USER,
    ADMIN
}
