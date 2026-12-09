package med.voll.api.Domain.ValidacoesConsulta.Agendamento;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.ValidacoesConsulta.ValidadorDeAgendamentos;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Repositorio.ConsultaRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidacaoConsultasNaMesmaData implements ValidadorDeAgendamentos {
    private ConsultaRepository consultaRepository;

    public ValidacaoConsultasNaMesmaData(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }


    public void validar(DadosAgendamentoConsulta dados){
        var dataConsulta = dados.data();
        var primeiroHorario = dados.data().withHour(7);
        var ultimaHora = dados.data().withHour(18);

        Boolean pacienteComConsultasNoMesmoDia = consultaRepository.existsByPacienteIdAndDataBetween(dados.idPaciente(), primeiroHorario, ultimaHora);

        if (pacienteComConsultasNoMesmoDia){
            throw new ValidacaoException("O paciente já possui uma consulta nessa data");
        }
    }
}
