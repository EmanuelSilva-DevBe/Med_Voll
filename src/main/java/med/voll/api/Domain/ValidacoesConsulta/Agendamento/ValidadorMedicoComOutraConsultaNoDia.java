package med.voll.api.Domain.ValidacoesConsulta.Agendamento;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.Consulta;
import med.voll.api.Domain.ValidacoesConsulta.ValidadorDeAgendamentos;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Repositorio.ConsultaRepository;
import med.voll.api.Repositorio.MedicoRespository;

public class ValidadorMedicoComOutraConsultaNoDia implements ValidadorDeAgendamentos {

    private ConsultaRepository consultaRepository;

    public ValidadorMedicoComOutraConsultaNoDia(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }


    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        var medicoComOutraConsultaNoMesmoHorario = consultaRepository.existsByMedicoIdAndDataAndMotivoCancelamentoIsNull(dados.idMedico(), dados.data());

        if (medicoComOutraConsultaNoMesmoHorario){
            throw new ValidacaoException("O médico já possui outra consulta agendada no mesmo horário");
        }


    }
}
