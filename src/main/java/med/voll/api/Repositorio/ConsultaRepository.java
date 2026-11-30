package med.voll.api.Repositorio;

import med.voll.api.Domain.Consulta;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
}
