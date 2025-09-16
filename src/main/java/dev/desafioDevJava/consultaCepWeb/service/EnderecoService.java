package dev.desafioDevJava.consultaCepWeb.service;

import dev.desafioDevJava.consultaCepWeb.model.Endereco;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EnderecoService {

    private final RestTemplate restTemplate;

    public EnderecoService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public Endereco consultarEndereco(String cep){
        try {
            String url = "https://viacep.com.br/ws/" + cep + "/json/";
            Endereco endereco = restTemplate.getForObject(url,Endereco.class);

            if (endereco == null || endereco.getCep()==null){
                throw new IllegalArgumentException("CEP invalido ou ñ encontrado.");
            }
            return endereco;
        }
        catch (Exception e){
            System.err.println("Erro ao consultar CEP: "+e.getMessage());
        }
        return null;
    }

}


