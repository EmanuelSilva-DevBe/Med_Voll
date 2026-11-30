package med.voll.api.Dtos.Medicos;

import med.voll.api.Domain.Medicos;
import med.voll.api.Domain.Endereco;
import med.voll.api.Domain.Especialidade;

public record DadosDetalhamentoMedico(
        Long id,
        String nome,
        String email,
        String telefone,
        String crm,
        Especialidade especialidade,
        Endereco endereco
        ) {

    public DadosDetalhamentoMedico(Medicos medicos){
        this(medicos.getId(), medicos.getNome(), medicos.getEmail(), medicos.getTelefone(), medicos.getCrm(),
                medicos.getEspecialidade(), medicos.getEndereco());
    }
}
