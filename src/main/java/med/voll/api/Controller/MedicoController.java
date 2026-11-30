package med.voll.api.Controller;

import jakarta.validation.Valid;
import med.voll.api.Dtos.Medicos.DadosAtualizaMedicos;
import med.voll.api.Dtos.Medicos.DadosDetalhamentoMedico;
import med.voll.api.Dtos.Medicos.DadosMedicos;
import med.voll.api.Dtos.Medicos.ListaDadosMedicos;
import med.voll.api.Services.MedicoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("medicos")
public class MedicoController {
    private final MedicoService service;

    public MedicoController(MedicoService service){
        this.service = service;
    }


    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoMedico> cadastrar(@RequestBody @Valid DadosMedicos dados, UriComponentsBuilder uriBuilder){
        var medico = service.cadastraMedico(dados);

        var uri =  uriBuilder.path("medicos/{id}").buildAndExpand(medico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DadosDetalhamentoMedico(medico));
    }

    @GetMapping()
    public  ResponseEntity<Page<ListaDadosMedicos>> listaMedicos(Pageable paginacao){
        var lista = service.listaMedicos(paginacao);

        return ResponseEntity.ok().body(lista);
    }

    //Aqui o id é enviado no corpo da requisição
    @PutMapping
    @Transactional
    public ResponseEntity<String> atualizaCadastroMedico(@RequestBody @Valid DadosAtualizaMedicos dados){
        var nomeMedico = service.atualizaMedico(dados);

        return ResponseEntity.ok("O médico " + nomeMedico + " foi atualizado.");
    }

    //Aqui o id é enviado no cabeçalho da URL
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<String> excluir(@PathVariable Long id){
        service.excluirMedico(id);

        return ResponseEntity.noContent().build();
    }
}
