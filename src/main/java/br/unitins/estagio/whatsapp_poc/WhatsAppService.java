package br.unitins.estagio.whatsapp_poc;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WhatsAppService {

    private final String API_URL = "https://graph.facebook.com/v22.0/1031121450083494/messages";
    private final String TOKEN = "EAAUdPGBK4RMBRCXDqvs3yNSiZANr7ZCYLwtCKkaxZAkazdRC78UT6hOFJcCD5cUXJe56I8cAvJRhYHvNPZB79HrmEoP6Tv7UFynvkwJQFdFZCcQfKMtWGAKdWhdNWUOUDNBzs5iLToZBvDXrhAsZB6K2XYUvQ742OPrQCWUcw8s8vfUS5pYhaXfjGHwQoYBLvplXXgoKW4uPItIXqjKOEldT7njAUKYIO8IQv41CZCA0PJFxZAT1WSZBc0CN3yeOoUdUDAscHwQb8dP93fl1meqQl0jAZDZD";

    public String enviarMensagem(String numeroDestino) {
        RestTemplate restTemplate = new RestTemplate();

        // Montando o objeto da mensagem (o mesmo que testamos no curl)
        MessageRequest body = MessageRequest.builder()
                .messaging_product("whatsapp")
                .to(numeroDestino)
                .type("template")
                .template(MessageRequest.Template.builder()
                        .name("hello_world")
                        .language(MessageRequest.Language.builder().code("en_US").build())
                        .build())
                .build();

        // Configurando os cabeçalhos (Authorization e Content-Type)
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(TOKEN);

        HttpEntity<MessageRequest> request = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(API_URL, request, String.class);
            return "Sucesso: " + response.getBody();
        } catch (Exception e) {
            return "Erro ao enviar: " + e.getMessage();
        }
    }
}