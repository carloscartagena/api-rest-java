package com.carloscartagena.legalapi.dto;

import com.carloscartagena.legalapi.model.Contract;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO para transferencia de datos de Contratos.
 * Se utiliza para las operaciones CRUD sobre contratos legales.
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractDTO {

    private Long id;

    @NotBlank(message = "El título del contrato es obligatorio")
    private String title;

    private String description;

    private String content;

    @NotNull(message = "El tipo de contrato es obligatorio")
    private Contract.ContractType contractType;

    private Contract.ContractStatus status;

    @NotBlank(message = "La parte A es obligatoria")
    private String partyA;

    @NotBlank(message = "La parte B es obligatoria")
    private String partyB;

    private BigDecimal amount;

    private String currency;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalDate signatureDate;

    private Long lawyerId;

    private String specialClauses;

    private LocalDateTime createdAt;
}
