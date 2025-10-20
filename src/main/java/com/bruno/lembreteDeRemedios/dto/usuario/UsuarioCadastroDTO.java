package com.bruno.lembreteDeRemedios.dto.usuario;

import jakarta.validation.constraints.Email;

public record UsuarioCadastroDTO(@Email String email, String senha) {

}
