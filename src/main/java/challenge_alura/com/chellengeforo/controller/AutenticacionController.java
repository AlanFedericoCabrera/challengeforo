package challenge_alura.com.chellengeforo.controller;

import challenge_alura.com.chellengeforo.domain.Usuario.LoginDTO;
import challenge_alura.com.chellengeforo.domain.Usuario.Usuario;
import challenge_alura.com.chellengeforo.infra.security.DatosJWTToken;
import challenge_alura.com.chellengeforo.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity autenticarUsuario(@RequestBody @Valid LoginDTO datosAutenticacionUsuario) {

        System.out.println("Intento de login");
        System.out.println("Username: " + datosAutenticacionUsuario.login());
        System.out.println("Clave: "+datosAutenticacionUsuario.clave());


        Authentication authToken = new UsernamePasswordAuthenticationToken(datosAutenticacionUsuario.login(),
                datosAutenticacionUsuario.clave());
        var usuarioAutenticado = authenticationManager.authenticate(authToken);
        var JWTtoken = tokenService.gerarToken((Usuario) usuarioAutenticado.getPrincipal());
        return ResponseEntity.ok(new DatosJWTToken(JWTtoken));
    }
}
