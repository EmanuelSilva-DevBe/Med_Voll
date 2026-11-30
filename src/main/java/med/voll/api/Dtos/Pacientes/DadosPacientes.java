package med.voll.api.Dtos.Pacientes;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import med.voll.api.Dtos.Endereco.DadosEndereco;

public record DadosPacientes(
        @NotBlank
        String nome,
        String cpf,
        @NotNull
        @Positive
        int idade,
        @NotBlank
        @Email
        String email,
        @NotBlank
        String telefone,
        @Valid
        DadosEndereco endereco) {

}
