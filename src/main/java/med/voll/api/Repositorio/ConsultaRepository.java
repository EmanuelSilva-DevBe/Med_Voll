package med.voll.api.Repositorio;

import med.voll.api.Domain.Consulta;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Optional;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {


    @Query("""
            select c from consultas c
            where c.paciente_id = :id            
            and
            c.data = :data            
            """)
    Boolean pacienteComConsultasNoMesmoDia(Long id, LocalDateTime data);
}
