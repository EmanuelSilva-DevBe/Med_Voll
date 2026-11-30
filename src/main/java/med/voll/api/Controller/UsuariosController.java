package med.voll.api.Controller;

import jakarta.validation.Valid;
import med.voll.api.Config.Auth.Token;
import med.voll.api.Config.Auth.TokenService;
import med.voll.api.Dtos.usuarios.DadosAutenticacao;
import med.voll.api.Domain.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class UsuariosController {

    private final AuthenticationManager manager;

    private final TokenService tokenService;

    public UsuariosController(AuthenticationManager manager, TokenService tokenService) {
        this.manager = manager;
        this.tokenService = tokenService;
    }


    @PostMapping
    public ResponseEntity login(@RequestBody @Valid DadosAutenticacao autenticacao) {

        var authToken = new UsernamePasswordAuthenticationToken(autenticacao.login(), autenticacao.senha());

        var auth = manager.authenticate(authToken);

        var tokenJWT = tokenService.geraToken((Usuario) auth.getPrincipal());

        return ResponseEntity.ok(new Token(tokenJWT));
    }

}
