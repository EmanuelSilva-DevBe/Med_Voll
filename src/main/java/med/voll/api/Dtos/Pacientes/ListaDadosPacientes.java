package med.voll.api.Dtos.Pacientes;

import med.voll.api.Domain.Paciente;

public record ListaDadosPacientes(
        String nome,
        int idade,
        String email,
        String telefone
) {
    public ListaDadosPacientes(Paciente paciente){
        this(paciente.getNome(), paciente.getIdade(), paciente.getEmail(),
                paciente.getTelefone());
    }

}
