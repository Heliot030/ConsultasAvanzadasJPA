package com.gestion.eventos.api.security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDto {
    @NotBlank(message = "El nombre del usuario no puede estar vacio")
    @Size(min = 4, max = 20, message = "el usuario debe de tener entre 4 y 20 caracteres")
    private String username;

    @NotBlank(message ="La contraseña  no puede estar vacio")
    @Size(min = 6, message = "La contraseña no puede ser menor a 6 caracteres")
    private String password;

    @NotBlank(message = "El email no puede estar vacio")
    @Email(message = "Debe de ser un correo Valido")
    private String email;

    @NotBlank(message = "El nombre no puede estar vacio")
    private String name;
    //si no llegan roleas nosotros lo creamos
    private Set<String> roles;
}
