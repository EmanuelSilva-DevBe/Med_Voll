package med.voll.api.Domain.ValidacoesConsulta.Agendamento;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.ValidacoesConsulta.ValidadorDeAgendamentos;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Repositorio.PacienteRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidacaoDePacienteInativo implements ValidadorDeAgendamentos {

    private PacienteRepository pacienteRepository;

    public ValidacaoDePacienteInativo(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public void validar(DadosAgendamentoConsulta dados){
        var paciente = pacienteRepository.findAtivoById(dados.idPaciente());

        if (dados.idPaciente() == null){
            throw new ValidacaoException("O id do usuário está nulo");
        }

        if (!paciente){
            throw new ValidacaoException("O usuário está inativo, entre em contato com o nosso administrativo");
        }

    }
}
