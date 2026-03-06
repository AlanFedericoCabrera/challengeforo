package challenge_alura.com.chellengeforo.domain.Usuario;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO (
        @NotBlank String login,
        @NotBlank String clave
){

}
