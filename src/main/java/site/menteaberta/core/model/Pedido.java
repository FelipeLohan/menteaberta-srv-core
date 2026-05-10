package site.menteaberta.core.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "pedido")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String pacienteId;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "whatsapp", column = @Column(name = "contato_whatsapp")),
        @AttributeOverride(name = "email",    column = @Column(name = "contato_email")),
        @AttributeOverride(name = "telefone", column = @Column(name = "contato_telefone"))
    })
    private ContatoPaciente contato;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private StatusPedido status = StatusPedido.ABERTO;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private OffsetDateTime criadoEm;
}
