package com.carloscartagena.legalapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad Contrato del sistema legal.
 * Representa contratos entre dos partes con montos, fechas y estados.
 * Gestiona todo el ciclo de vida de un contrato desde borrador hasta finalización.
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "contratos")
public class Contract {

    /**
     * Tipos de contratos soportados.
     */
    public enum ContractType {
        COMPRAVENTA,         // Contrato de compraventa
        ARRENDAMIENTO,       // Contrato de arrendamiento/alquiler
        PRESTACION_SERVICIOS,// Contrato de prestación de servicios
        LABORAL,             // Contrato laboral
        SOCIEDAD,            // Contrato de sociedad
        MANDATO,             // Contrato de mandato
        PRESTAMO,            // Contrato de préstamo
        CONFIDENCIALIDAD,    // Acuerdo de confidencialidad (NDA)
        FRANQUICIA,          // Contrato de franquicia
        OTRO                 // Otro tipo de contrato
    }

    /**
     * Estados posibles de un contrato.
     */
    public enum ContractStatus {
        BORRADOR,            // En proceso de redacción
        NEGOCIACION,         // En negociación entre partes
        PENDIENTE_FIRMA,     // Pendiente de firma
        VIGENTE,             // Contrato vigente/activo
        VENCIDO,             // Contrato vencido
        RESCINDIDO,          // Contrato rescindido
        FINALIZADO           // Contrato finalizado exitosamente
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false)
    private String title;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String description;

    @Column(name = "contenido", columnDefinition = "LONGTEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_contrato", nullable = false)
    private ContractType contractType;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    @Builder.Default
    private ContractStatus status = ContractStatus.BORRADOR;

    @Column(name = "parte_a", nullable = false)
    private String partyA;

    @Column(name = "parte_b", nullable = false)
    private String partyB;

    @Column(name = "monto", precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "moneda")
    @Builder.Default
    private String currency = "BOB";

    @Column(name = "fecha_inicio")
    private LocalDate startDate;

    @Column(name = "fecha_fin")
    private LocalDate endDate;

    @Column(name = "fecha_firma")
    private LocalDate signatureDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "abogado_id")
    private User lawyer;

    @Column(name = "clausulas_especiales", columnDefinition = "TEXT")
    private String specialClauses;

    @Column(name = "fecha_creacion")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "fecha_actualizacion")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
