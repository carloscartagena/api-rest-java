package com.carloscartagena.legalapi.dto;

import com.carloscartagena.legalapi.model.Consultation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para transferencia de datos de Consultas Legales.
 * Se utiliza para las operaciones CRUD sobre consultas.
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsultationDTO {

    private Long id;

    @NotBlank(message = "El asunto de la consulta es obligatorio")
    private String subject;

    @NotBlank(message = "La descripción es obligatoria")
    private String description;

    private String response;

    private Consultation.ConsultationStatus status;

    @NotNull(message = "El área legal es obligatoria")
    private Consultation.LegalArea legalArea;

    private Consultation.Priority priority;

    private Long clientId;

    private Long lawyerId;

    private String internalNotes;

    private LocalDateTime createdAt;

    private LocalDateTime respondedAt;
}
