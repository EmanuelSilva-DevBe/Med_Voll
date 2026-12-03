package med.voll.api.Domain.ValidacoesConsulta;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import org.springframework.data.geo.Distance;

import java.time.Duration;
import java.time.LocalDateTime;

public class ValidarAntecedencia {
    public void validarAntecedencia(DadosAgendamentoConsulta dados) {
        var dataDaConsulta = dados.data();
        var dataAgora = LocalDateTime.now();


        var diferenca = Duration.between(dataAgora, dataDaConsulta).toMinutes();


        if (diferenca < 30) {
            throw new ValidacaoException("O agendamento de uma consulta deve ser feito com até 30 minutos de antecedência");
        }
    }
}
