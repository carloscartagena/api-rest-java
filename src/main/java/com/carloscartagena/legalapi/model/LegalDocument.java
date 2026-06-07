package com.carloscartagena.legalapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad Documento Legal del sistema.
 * Representa documentos jurídicos como demandas, escrituras, poderes, etc.
 * Cada documento está asociado a un usuario (cliente) y opcionalmente a un abogado.
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "documentos_legales")
public class LegalDocument {

    /**
     * Tipos de documentos legales soportados por el sistema.
     */
    public enum DocumentType {
        DEMANDA,          // Demanda judicial
        ESCRITURA,        // Escritura pública
        PODER,            // Poder notarial
        CONTRATO,         // Contrato general
        MEMORIAL,         // Memorial judicial
        DICTAMEN,         // Dictamen legal
        RESOLUCION,       // Resolución administrativa
        SENTENCIA,        // Sentencia judicial
        ACTA,             // Acta notarial
        CERTIFICADO,      // Certificado legal
        OTRO              // Otro tipo de documento
    }

    /**
     * Estados posibles de un documento legal.
     */
    public enum DocumentStatus {
        BORRADOR,         // En proceso de redacción
        EN_REVISION,      // Siendo revisado por el abogado
        APROBADO,         // Aprobado y listo para firma
        FIRMADO,          // Firmado por las partes
        PRESENTADO,       // Presentado ante la autoridad
        ARCHIVADO,        // Archivado/finalizado
        RECHAZADO         // Rechazado o anulado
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
    @Column(name = "tipo_documento", nullable = false)
    private DocumentType documentType;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    @Builder.Default
    private DocumentStatus status = DocumentStatus.BORRADOR;

    @Column(name = "numero_expediente")
    private String caseNumber;

    @Column(name = "juzgado")
    private String court;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private User client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "abogado_id")
    private User lawyer;

    @Column(name = "fecha_creacion")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "fecha_actualizacion")
    private LocalDateTime updatedAt;

    @Column(name = "fecha_vencimiento")
    private LocalDateTime expiresAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
