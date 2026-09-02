package dev.java10x.CadastroDeNinjas.Ninjas;

import org.springframework.stereotype.Component;

@Component // o mapper é um componente
public class NinjaMapper {
    public NinjaModel map(NinjaDTO ninjaDTO){ // Mapeando para o spring identificar que o valor de DTO está referenciando o valor de model.
        NinjaModel ninjaModel = new NinjaModel();
        ninjaModel.setId(ninjaDTO.getId());
        ninjaModel.setNome(ninjaDTO.getNome());
        ninjaModel.setEmail(ninjaDTO.getEmail());
        ninjaModel.setImgUrl(ninjaDTO.getImgUrl());
        ninjaModel.setIdade(ninjaDTO.getIdade());
        ninjaModel.setRank(ninjaDTO.getRank());

        return ninjaModel;
    }
    //DTO nao muda o código, mas é uma boa prática por organização e segurança

    // Agora tenho que fazer o caminho inverso
    public NinjaDTO map(NinjaModel ninjaModel){ // Mapeando para o spring identificar que o valor de model está referenciando o valor de DTO.
        NinjaDTO ninjaDTO = new NinjaDTO();
        ninjaDTO.setId(ninjaModel.getId());
        ninjaDTO.setNome(ninjaModel.getNome());
        ninjaDTO.setEmail(ninjaModel.getEmail());
        ninjaDTO.setImgUrl(ninjaModel.getImgUrl());
        ninjaDTO.setIdade(ninjaModel.getIdade());
        ninjaDTO.setRank(ninjaModel.getRank());

        return ninjaDTO;
    }
}
