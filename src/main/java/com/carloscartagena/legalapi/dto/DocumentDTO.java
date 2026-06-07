package com.carloscartagena.legalapi.dto;

import com.carloscartagena.legalapi.model.LegalDocument;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para transferencia de datos de Documentos Legales.
 * Se utiliza para las operaciones CRUD sobre documentos.
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentDTO {

    private Long id;

    @NotBlank(message = "El título del documento es obligatorio")
    private String title;

    private String description;

    private String content;

    @NotNull(message = "El tipo de documento es obligatorio")
    private LegalDocument.DocumentType documentType;

    private LegalDocument.DocumentStatus status;

    private String caseNumber;

    private String court;

    private Long clientId;

    private Long lawyerId;

    private LocalDateTime createdAt;

    private LocalDateTime expiresAt;
}
