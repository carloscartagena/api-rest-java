package com.carloscartagena.legalapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad Consulta Legal del sistema.
 * Representa consultas realizadas por clientes a abogados.
 * Incluye área legal, prioridad y seguimiento del estado.
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "consultas")
public class Consultation {

    /**
     * Estados posibles de una consulta legal.
     */
    public enum ConsultationStatus {
        PENDIENTE,           // Consulta recibida, pendiente de asignación
        ASIGNADA,            // Asignada a un abogado
        EN_PROCESO,          // En proceso de atención
        RESPONDIDA,          // Consulta respondida
        CERRADA,             // Consulta cerrada/finalizada
        CANCELADA            // Consulta cancelada
    }

    /**
     * Áreas del derecho para clasificación de consultas.
     */
    public enum LegalArea {
        CIVIL,               // Derecho civil
        PENAL,               // Derecho penal
        LABORAL,             // Derecho laboral
        COMERCIAL,           // Derecho comercial
        FAMILIAR,            // Derecho de familia
        ADMINISTRATIVO,      // Derecho administrativo
        CONSTITUCIONAL,      // Derecho constitucional
        TRIBUTARIO,          // Derecho tributario
        AMBIENTAL,           // Derecho ambiental
        INTERNACIONAL,       // Derecho internacional
        PROPIEDAD_INTELECTUAL, // Propiedad intelectual
        OTRO                 // Otra área
    }

    /**
     * Niveles de prioridad de la consulta.
     */
    public enum Priority {
        BAJA,                // Prioridad baja - consulta informativa
        MEDIA,               // Prioridad media - consulta estándar
        ALTA,                // Prioridad alta - requiere atención pronta
        URGENTE              // Urgente - requiere atención inmediata
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "asunto", nullable = false)
    private String subject;

    @Column(name = "descripcion", columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "respuesta", columnDefinition = "TEXT")
    private String response;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    @Builder.Default
    private ConsultationStatus status = ConsultationStatus.PENDIENTE;

    @Enumerated(EnumType.STRING)
    @Column(name = "area_legal", nullable = false)
    private LegalArea legalArea;

    @Enumerated(EnumType.STRING)
    @Column(name = "prioridad", nullable = false)
    @Builder.Default
    private Priority priority = Priority.MEDIA;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private User client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "abogado_id")
    private User lawyer;

    @Column(name = "notas_internas", columnDefinition = "TEXT")
    private String internalNotes;

    @Column(name = "fecha_creacion")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "fecha_respuesta")
    private LocalDateTime respondedAt;

    @Column(name = "fecha_cierre")
    private LocalDateTime closedAt;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
