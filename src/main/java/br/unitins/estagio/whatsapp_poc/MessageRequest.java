package br.unitins.estagio.whatsapp_poc;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MessageRequest {
private String messaging_product;
private String to;
private String type;
private Template template;

@Data
@Builder
public static class Template{
    private String name;
    private Language language;
    
}
@Data
@Builder
public static class Language{
    private String code;
}

}

