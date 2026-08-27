package dev.java10x.CadastroDeNinjas.Missoes;

import dev.java10x.CadastroDeNinjas.Ninjas.NinjaModel;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class MissoesService {

    private MissoesRepository missoesRepository;

    public MissoesService(MissoesRepository missoesRepository){
        this.missoesRepository = missoesRepository;
    }

    // Listar as missoes
    public List<MissoesModel> listarMissoes(){
        return missoesRepository.findAll();
    }

    // Criar missao
    public MissoesModel criarMissao(MissoesModel missao){
        return missoesRepository.save(missao);
    }

    // Deletar missao
    public void deletarMissaoPorId(Long id){
        missoesRepository.deleteById(id);
    }

    //Atualizar missao
    public MissoesModel atualizarMissaoPorId(MissoesModel missaoAtualizada, Long id){
        if(missoesRepository.existsById(id)){
            missaoAtualizada.setId(id);
            return missoesRepository.save(missaoAtualizada);
        }
        return null;
    }
}
