package med.voll.api.Medicos;

import med.voll.api.Endereco.Endereco;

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
