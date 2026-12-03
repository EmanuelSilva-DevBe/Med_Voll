package med.voll.api.Domain.ValidacoesConsulta;

import med.voll.api.Config.Exceptions.ValidacaoException;
import med.voll.api.Dtos.Consulta.DadosAgendamentoConsulta;
import med.voll.api.Repositorio.MedicoRespository;

public class ValidacaoDeMedicoInativo {

    private MedicoRespository medicoRespository;

    public ValidacaoDeMedicoInativo(MedicoRespository medicoRespository){
        this.medicoRespository = medicoRespository;
    }


    public void validar(DadosAgendamentoConsulta dados){
        var medicoAtivo = medicoRespository.findAtivoById(dados.idMedico());


        if (dados.idMedico() == null){
            throw new ValidacaoException("O médico não foi identificado");
        }

        if(!medicoAtivo){
            throw new ValidacaoException("A consulta não pode ser agendada com o médico pois ele não esta mais em nossa carteira");
        }

    }

}
