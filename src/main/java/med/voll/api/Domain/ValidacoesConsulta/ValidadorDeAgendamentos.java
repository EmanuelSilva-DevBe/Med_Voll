package med.voll.api.Domain.ValidacoesConsulta;

import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;

public interface ValidadorDeAgendamentos {
    void validar(DadosAgendamentoConsulta dados);

}
