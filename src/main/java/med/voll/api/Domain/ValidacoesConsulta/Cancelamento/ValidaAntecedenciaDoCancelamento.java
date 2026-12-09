package med.voll.api.Domain.ValidacoesConsulta.Cancelamento;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.Consulta;
import med.voll.api.Domain.ValidacoesConsulta.ValidadorDeAgendamentos;
import med.voll.api.Domain.ValidacoesConsulta.ValidadorDeCancelamento;
import med.voll.api.Dtos.Consulta.DadosCancelamentoConsulta;
import med.voll.api.Repositorio.ConsultaRepository;
import org.springframework.data.geo.Distance;

import java.time.Duration;
import java.time.LocalDateTime;

public class ValidaAntecedenciaDoCancelamento implements ValidadorDeCancelamento {

    private ConsultaRepository consultaRepository;

    public ValidaAntecedenciaDoCancelamento(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }


    @Override
    public void validador(DadosCancelamentoConsulta dadosCancelamento) {
        var consulta = consultaRepository.getReferenceById(dadosCancelamento.idConsulta());

        var agora = LocalDateTime.now();

        var diferenca = Duration.between(agora, consulta.getData()).toHours();

        if (diferenca > 24){
            throw new ValidacaoException("Só é possível fazer o cancelamento da consulta com, no máximo, 24 horas de antecedência");
        }

    }
}
