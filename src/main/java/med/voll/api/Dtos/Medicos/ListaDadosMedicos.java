package med.voll.api.Dtos.Medicos;

import med.voll.api.Domain.Medicos;
import med.voll.api.Domain.Especialidade;

public record ListaDadosMedicos(
        Long id,
        String nome,
        String email,
        String crm,
        Especialidade especialidade
) {

    public ListaDadosMedicos (Medicos medico){
        this(medico.getId(), medico.getNome(), medico.getCrm(), medico.getEmail(), medico.getEspecialidade());
    }
}
