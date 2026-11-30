package med.voll.api.Services;

import med.voll.api.Domain.Medicos;
import med.voll.api.Dtos.Medicos.DadosAtualizaMedicos;
import med.voll.api.Dtos.Medicos.DadosMedicos;
import med.voll.api.Dtos.Medicos.ListaDadosMedicos;
import med.voll.api.Repositorio.MedicoRespository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MedicoService {

    private final MedicoRespository repository;

    public MedicoService(MedicoRespository repository){
        this.repository = repository;
    }

    public Medicos cadastraMedico(DadosMedicos dados){
        var medico = new Medicos(dados);

        return repository.save(medico);
    }


    public Page<ListaDadosMedicos> listaMedicos(Pageable paginacao){
        return repository.findAllByAtivoTrue(paginacao)
                .map(ListaDadosMedicos::new);
    }

    public String atualizaMedico(DadosAtualizaMedicos dados){
        var medico = repository.getReferenceById(dados.id());

        medico.atualizaInformacoes(dados);

        return medico.getNome();
    }

    //exclusão lógica
    public void excluirMedico(Long id){
        var medico = repository.getReferenceById(id);

        medico.excluir();
    }
}
