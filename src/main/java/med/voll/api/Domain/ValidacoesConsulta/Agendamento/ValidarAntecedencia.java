package med.voll.api.Domain.ValidacoesConsulta.Agendamento;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.ValidacoesConsulta.ValidadorDeAgendamentos;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ValidarAntecedencia implements ValidadorDeAgendamentos {
    public void validar(DadosAgendamentoConsulta dados) {
        var dataDaConsulta = dados.data();
        var dataAgora = LocalDateTime.now();


        var diferenca = Duration.between(dataAgora, dataDaConsulta).toMinutes();


        if (diferenca < 30) {
            throw new ValidacaoException("O agendamento de uma consulta deve ser feito com até 30 minutos de antecedência");
        }
    }
}
