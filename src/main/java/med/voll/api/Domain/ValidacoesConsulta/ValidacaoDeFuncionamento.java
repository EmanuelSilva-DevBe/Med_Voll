package med.voll.api.Domain.ValidacoesConsulta;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;

import java.time.DayOfWeek;

public class ValidacaoDeFuncionamento {

    public void validar(DadosAgendamentoConsulta dados){
        var dataDaConsulta = dados.data();


        var domingo = dataDaConsulta.getDayOfWeek().equals(DayOfWeek.SUNDAY);
        var antesDaAbertura = dataDaConsulta.getHour() < 7;
        var depoisDoFechamento = dataDaConsulta.getHour() > 18;
        var diferencaDeTrintaMinutos = dataDaConsulta;


        if (domingo || antesDaAbertura || depoisDoFechamento) {
            throw new ValidacaoException("A consulta só pode ser marcada dentro dos horários de funcionamento");
        }


    }
}
