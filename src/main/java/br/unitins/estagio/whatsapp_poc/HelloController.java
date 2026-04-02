package br.unitins.estagio.whatsapp_poc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @Autowired
    private WhatsAppService whatsAppService;

    @GetMapping("/enviar")
    public String enviarMensagem(@RequestParam("numero") String numero) {
        return whatsAppService.enviarMensagem(numero);
    }
}
