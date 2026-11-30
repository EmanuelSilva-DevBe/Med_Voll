package med.voll.api.Services;

import jakarta.persistence.EntityNotFoundException;
import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.Consulta;
import med.voll.api.Domain.Especialidade;
import med.voll.api.Domain.Medicos;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Dtos.Consulta.DadosCancelamentoConsulta;
import med.voll.api.Repositorio.ConsultaRepository;
import med.voll.api.Repositorio.MedicoRespository;
import med.voll.api.Repositorio.PacienteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final MedicoRespository medicoRespository;
    private final PacienteRepository pacienteRepository;

    public ConsultaService(ConsultaRepository consultaRepository,  MedicoRespository medicoRespository, PacienteRepository pacienteRepository) {
        this.consultaRepository = consultaRepository;
        this.medicoRespository = medicoRespository;
        this.pacienteRepository = pacienteRepository;
    }

    public void agendar(DadosAgendamentoConsulta dados){
        if (!pacienteRepository.existsById(dados.idPaciente())){
            throw new ValidacaoException("O paciente informado não foi encontrado");
        }
        if (dados.idMedico() != null && !medicoRespository.existsById(dados.idMedico())){
            throw new ValidacaoException("O médico informado não existe");
        }



        var paciente = pacienteRepository.getReferenceById(dados.idPaciente());

        var medico = escolheMedico(dados);

        var consulta = new Consulta(medico, paciente, dados.data());

        consultaRepository.save(consulta);
    }

    private Medicos escolheMedico(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() != null){
            return medicoRespository.getReferenceById(dados.idMedico());
        }

        if (dados.especialidade() == null){
            throw new ValidacaoException("O campo especialidade é obrigatório");
        }

        return medicoRespository.escolhaDoMedicoSemConsultaNaData(dados.especialidade(),dados.data());
    }


    public void cancelarConsulta(DadosCancelamentoConsulta dados){
        var consulta =  consultaRepository.getReferenceById(dados.idConsulta());

        if (!consultaRepository.existsById(dados.idConsulta())){
            throw new ValidacaoException("A consulta não foi encontrada em nossa base");
        }

        if (dados.dataCancelamento().plusHours(24).isAfter(consulta.getData())){
            throw new ValidacaoException("A consulta só pode ser cancelada com 24 horas de antecedência");
        }

        if (dados.motivoCancelamento() == null){
            throw new ValidacaoException("Precisa haver um motivo de cancelamento");
        }

        consulta.cancelaConsulta();

    }
}
