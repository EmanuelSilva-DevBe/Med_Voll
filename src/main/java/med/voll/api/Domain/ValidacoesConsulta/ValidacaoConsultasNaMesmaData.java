package med.voll.api.Domain.ValidacoesConsulta;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Repositorio.ConsultaRepository;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

public class ValidacaoConsultasNaMesmaData {
    private ConsultaRepository consultaRepository;

    public ValidacaoConsultasNaMesmaData(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }


    public void validar(DadosAgendamentoConsulta dados){
        var dataConsulta = dados.data();
        Boolean pacienteComConsultasNoMesmoDia = consultaRepository.pacienteComConsultasNoMesmoDia(dados.idPaciente(), dataConsulta);

        if (pacienteComConsultasNoMesmoDia){
            throw new ValidacaoException("O paciente já possui uma consulta nessa data");
        }
    }
}
