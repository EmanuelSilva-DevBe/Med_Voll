package med.voll.api.Domain.ValidacoesConsulta.Agendamento;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.ValidacoesConsulta.ValidadorDeAgendamentos;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;

@Component
public class ValidacaoDeFuncionamento implements ValidadorDeAgendamentos {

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
