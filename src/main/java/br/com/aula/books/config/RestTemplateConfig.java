package br.com.aula.books.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/*
 * Classe de configuração.
 *
 * Aqui criamos um RestTemplate para consumir APIs externas.
 *
 * O RestTemplate será usado no ProductService para chamar a DummyJSON.
 */
@Configuration
public class RestTemplateConfig {

    /*
     * @Bean informa ao Spring:
     *
     * "Crie esse objeto e gerencie ele para mim."
     *
     * Assim, podemos injetar RestTemplate no Service usando construtor.
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
