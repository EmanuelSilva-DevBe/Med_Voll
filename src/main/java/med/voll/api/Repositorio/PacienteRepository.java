package med.voll.api.Repositorio;

import jakarta.validation.constraints.NotNull;
import med.voll.api.Domain.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {


    @Query("""
            select p.ativo
            from paciente p
            where
            p.id = :id
            """)
    Boolean findAtivoById(@NotNull Long id);
}
