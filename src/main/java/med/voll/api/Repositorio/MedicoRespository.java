package med.voll.api.Repositorio;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import med.voll.api.Domain.Especialidade;
import med.voll.api.Domain.Medicos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface MedicoRespository extends JpaRepository<Medicos, Long> {
    Page<Medicos> findAllByAtivoTrue(Pageable paginacao);

    @Query("""
            select m from medico m
            where
            m.ativo = true                        
            and 
            m.especialidade = :especialidade
            and
            m.id not in(
                        select c.medico.id from consulta c
                        where c.data = :data            
                        )                                    
            order by rand()
            limit 1                              
            """)
    Medicos escolhaDoMedicoSemConsultaNaData(Especialidade especialidade, @NotNull @Future LocalDateTime data);


    @Query("""
            SELECT m FROM medico m
            WHERE             
            m.id = :id
            and
            m.ativo = true                                                                                                                      
            """)
    Boolean findAtivoById(Long id);

}
