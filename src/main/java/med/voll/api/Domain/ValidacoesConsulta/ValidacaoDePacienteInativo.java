package med.voll.api.Domain.ValidacoesConsulta;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Domain.Paciente;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Repositorio.PacienteRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.web.client.HttpClientErrorException;

public class ValidacaoDePacienteInativo {

    private PacienteRepository pacienteRepository;

    public ValidacaoDePacienteInativo(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public void validar(DadosAgendamentoConsulta dados){
        var paciente = pacienteRepository.findAtivoById(dados.idPaciente());

        if (dados.idPaciente() == null){
            throw new ValidacaoException("O id do usuário está nulo");
        }

        if (!paciente){
            throw new ValidacaoException("O usuário está inativo, entre em contato com o nosso administrativo");
        }

    }
}
