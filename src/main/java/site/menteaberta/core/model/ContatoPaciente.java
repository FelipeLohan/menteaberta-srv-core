package site.menteaberta.core.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class ContatoPaciente {
    private String whatsapp;
    private String email;
    private String telefone;
}
