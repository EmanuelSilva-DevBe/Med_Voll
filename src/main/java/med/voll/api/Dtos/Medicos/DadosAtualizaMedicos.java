package med.voll.api.Dtos.Medicos;

import jakarta.validation.constraints.NotNull;
import med.voll.api.Dtos.Endereco.DadosEndereco;

public record DadosAtualizaMedicos(
        @NotNull
        Long id,
        String nome,
        String telefone,
        DadosEndereco endereco
) {
}
