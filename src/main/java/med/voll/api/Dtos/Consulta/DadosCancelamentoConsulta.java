package med.voll.api.Dtos.Consulta;

import jakarta.validation.constraints.NotNull;
import med.voll.api.Domain.MotivoCancelamento;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

public record DadosCancelamentoConsulta(

        @NotNull
        Long idConsulta,

        @NotNull
        MotivoCancelamento motivoCancelamento,

        LocalDateTime dataCancelamento

) {
    public DadosCancelamentoConsulta(Long idConsulta, MotivoCancelamento motivoCancelamento) {
        this(idConsulta, motivoCancelamento, LocalDateTime.now(ZoneOffset.of("-03:00")));
    }
}
