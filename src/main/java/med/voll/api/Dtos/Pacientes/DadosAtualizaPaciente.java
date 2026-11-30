package med.voll.api.Dtos.Pacientes;

import jakarta.validation.constraints.NotNull;
import med.voll.api.Dtos.Endereco.DadosEndereco;

public record DadosAtualizaPaciente(
        @NotNull
        Long id,
        String email,
        String nome,
        DadosEndereco endereco
) {
}
