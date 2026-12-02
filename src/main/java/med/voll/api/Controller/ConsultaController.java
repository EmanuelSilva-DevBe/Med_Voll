package med.voll.api.Controller;

import jakarta.validation.Valid;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Dtos.Consulta.DadosCancelamentoConsulta;
import med.voll.api.Dtos.Consulta.DadosDetalhamentoConsulta;
import med.voll.api.Services.ConsultaService;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping("agendar")
    @Transactional
    public ResponseEntity agendar(@RequestBody @Valid DadosAgendamentoConsulta dados){
        consultaService.agendar(dados);
        return ResponseEntity.ok(new DadosDetalhamentoConsulta(null, null, null, null));
    }

    @DeleteMapping("cancelar")
    @Transactional
    public ResponseEntity cancelaConsulta(DadosCancelamentoConsulta dados){
        consultaService.cancelarConsulta(dados);

        return ResponseEntity.ok("Consulta cancelada");
    }
}
