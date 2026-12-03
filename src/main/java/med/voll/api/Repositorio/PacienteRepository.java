package med.voll.api.Repositorio;

import jakarta.validation.constraints.NotNull;
import med.voll.api.Domain.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {


    Boolean findAtivoById(@NotNull Long aLong);
}
