package med.voll.api.Domain.ValidacoesConsulta;

import med.voll.api.Dtos.Consulta.DadosCancelamentoConsulta;

public interface ValidadorDeCancelamento {
    void validador(DadosCancelamentoConsulta dadosCancelamento);
}
