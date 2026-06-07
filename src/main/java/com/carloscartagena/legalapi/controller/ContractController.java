package com.carloscartagena.legalapi.controller;

import com.carloscartagena.legalapi.dto.ApiResponse;
import com.carloscartagena.legalapi.dto.ContractDTO;
import com.carloscartagena.legalapi.model.Contract;
import com.carloscartagena.legalapi.service.ContractService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de contratos legales.
 * Proporciona operaciones CRUD completas para contratos entre partes.
 * Requiere autenticación JWT para todos los endpoints.
 *
 * @author Carlos Cartagena Álvarez
 */
@RestController
@RequestMapping("/contracts")
@RequiredArgsConstructor
@Tag(name = "Contratos", description = "Gestión de contratos legales (compraventa, arrendamiento, servicios, etc.)")
@SecurityRequirement(name = "Bearer Authentication")
public class ContractController {

    private final ContractService contractService;

    /**
     * Obtiene todos los contratos.
     * GET /api/contracts
     * Acceso: ADMIN, LAWYER
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Listar todos los contratos", description = "Obtiene la lista completa de contratos (solo ADMIN y LAWYER)")
    public ResponseEntity<ApiResponse<List<ContractDTO>>> getAllContracts() {
        List<ContractDTO> contracts = contractService.getAllContracts();
        return ResponseEntity.ok(ApiResponse.success("Contratos obtenidos exitosamente", contracts));
    }

    /**
     * Obtiene un contrato por su ID.
     * GET /api/contracts/{id}
     * Acceso: Todos los roles autenticados
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener contrato por ID", description = "Obtiene un contrato específico por su identificador")
    public ResponseEntity<ApiResponse<ContractDTO>> getContractById(@PathVariable Long id) {
        ContractDTO contract = contractService.getContractById(id);
        return ResponseEntity.ok(ApiResponse.success("Contrato encontrado", contract));
    }

    /**
     * Obtiene contratos por abogado responsable.
     * GET /api/contracts/lawyer/{lawyerId}
     * Acceso: ADMIN, LAWYER
     */
    @GetMapping("/lawyer/{lawyerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Contratos por abogado", description = "Lista los contratos asignados a un abogado específico")
    public ResponseEntity<ApiResponse<List<ContractDTO>>> getContractsByLawyer(@PathVariable Long lawyerId) {
        List<ContractDTO> contracts = contractService.getContractsByLawyer(lawyerId);
        return ResponseEntity.ok(ApiResponse.success("Contratos del abogado obtenidos", contracts));
    }

    /**
     * Obtiene contratos por tipo.
     * GET /api/contracts/type/{contractType}
     * Acceso: ADMIN, LAWYER
     */
    @GetMapping("/type/{contractType}")
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Contratos por tipo", description = "Lista los contratos de un tipo específico")
    public ResponseEntity<ApiResponse<List<ContractDTO>>> getContractsByType(
            @PathVariable Contract.ContractType contractType
    ) {
        List<ContractDTO> contracts = contractService.getContractsByType(contractType);
        return ResponseEntity.ok(ApiResponse.success("Contratos filtrados por tipo", contracts));
    }

    /**
     * Crea un nuevo contrato.
     * POST /api/contracts
     * Acceso: ADMIN, LAWYER
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Crear contrato", description = "Crea un nuevo contrato legal en el sistema")
    public ResponseEntity<ApiResponse<ContractDTO>> createContract(
            @Valid @RequestBody ContractDTO contractDTO
    ) {
        ContractDTO createdContract = contractService.createContract(contractDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Contrato creado exitosamente", createdContract));
    }

    /**
     * Actualiza un contrato existente.
     * PUT /api/contracts/{id}
     * Acceso: ADMIN, LAWYER
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Actualizar contrato", description = "Actualiza los datos de un contrato existente")
    public ResponseEntity<ApiResponse<ContractDTO>> updateContract(
            @PathVariable Long id,
            @Valid @RequestBody ContractDTO contractDTO
    ) {
        ContractDTO updatedContract = contractService.updateContract(id, contractDTO);
        return ResponseEntity.ok(ApiResponse.success("Contrato actualizado exitosamente", updatedContract));
    }

    /**
     * Elimina un contrato.
     * DELETE /api/contracts/{id}
     * Acceso: Solo ADMIN
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar contrato", description = "Elimina un contrato del sistema (solo ADMIN)")
    public ResponseEntity<ApiResponse<Void>> deleteContract(@PathVariable Long id) {
        contractService.deleteContract(id);
        return ResponseEntity.ok(ApiResponse.success("Contrato eliminado exitosamente"));
    }
}
