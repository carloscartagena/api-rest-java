package com.carloscartagena.legalapi.controller;

import com.carloscartagena.legalapi.dto.ApiResponse;
import com.carloscartagena.legalapi.dto.DocumentDTO;
import com.carloscartagena.legalapi.service.DocumentService;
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
 * Controlador REST para la gestión de documentos legales.
 * Proporciona operaciones CRUD completas con control de acceso basado en roles.
 * Requiere autenticación JWT para todos los endpoints.
 *
 * @author Carlos Cartagena Álvarez
 */
@RestController
@RequestMapping("/documents")
@RequiredArgsConstructor
@Tag(name = "Documentos Legales", description = "Gestión de documentos jurídicos (demandas, escrituras, poderes, etc.)")
@SecurityRequirement(name = "Bearer Authentication")
public class DocumentController {

    private final DocumentService documentService;

    /**
     * Obtiene todos los documentos legales.
     * GET /api/documents
     * Acceso: ADMIN, LAWYER
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Listar todos los documentos", description = "Obtiene la lista completa de documentos legales (solo ADMIN y LAWYER)")
    public ResponseEntity<ApiResponse<List<DocumentDTO>>> getAllDocuments() {
        List<DocumentDTO> documents = documentService.getAllDocuments();
        return ResponseEntity.ok(ApiResponse.success("Documentos obtenidos exitosamente", documents));
    }

    /**
     * Obtiene un documento por su ID.
     * GET /api/documents/{id}
     * Acceso: Todos los roles autenticados
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener documento por ID", description = "Obtiene un documento legal específico por su identificador")
    public ResponseEntity<ApiResponse<DocumentDTO>> getDocumentById(@PathVariable Long id) {
        DocumentDTO document = documentService.getDocumentById(id);
        return ResponseEntity.ok(ApiResponse.success("Documento encontrado", document));
    }

    /**
     * Obtiene documentos por cliente.
     * GET /api/documents/client/{clientId}
     * Acceso: ADMIN, LAWYER
     */
    @GetMapping("/client/{clientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Documentos por cliente", description = "Lista los documentos de un cliente específico")
    public ResponseEntity<ApiResponse<List<DocumentDTO>>> getDocumentsByClient(@PathVariable Long clientId) {
        List<DocumentDTO> documents = documentService.getDocumentsByClient(clientId);
        return ResponseEntity.ok(ApiResponse.success("Documentos del cliente obtenidos", documents));
    }

    /**
     * Obtiene documentos por abogado.
     * GET /api/documents/lawyer/{lawyerId}
     * Acceso: ADMIN, LAWYER
     */
    @GetMapping("/lawyer/{lawyerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Documentos por abogado", description = "Lista los documentos asignados a un abogado")
    public ResponseEntity<ApiResponse<List<DocumentDTO>>> getDocumentsByLawyer(@PathVariable Long lawyerId) {
        List<DocumentDTO> documents = documentService.getDocumentsByLawyer(lawyerId);
        return ResponseEntity.ok(ApiResponse.success("Documentos del abogado obtenidos", documents));
    }

    /**
     * Crea un nuevo documento legal.
     * POST /api/documents
     * Acceso: ADMIN, LAWYER
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Crear documento", description = "Crea un nuevo documento legal en el sistema")
    public ResponseEntity<ApiResponse<DocumentDTO>> createDocument(
            @Valid @RequestBody DocumentDTO documentDTO
    ) {
        DocumentDTO createdDocument = documentService.createDocument(documentDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Documento creado exitosamente", createdDocument));
    }

    /**
     * Actualiza un documento legal existente.
     * PUT /api/documents/{id}
     * Acceso: ADMIN, LAWYER
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'LAWYER')")
    @Operation(summary = "Actualizar documento", description = "Actualiza los datos de un documento legal existente")
    public ResponseEntity<ApiResponse<DocumentDTO>> updateDocument(
            @PathVariable Long id,
            @Valid @RequestBody DocumentDTO documentDTO
    ) {
        DocumentDTO updatedDocument = documentService.updateDocument(id, documentDTO);
        return ResponseEntity.ok(ApiResponse.success("Documento actualizado exitosamente", updatedDocument));
    }

    /**
     * Elimina un documento legal.
     * DELETE /api/documents/{id}
     * Acceso: Solo ADMIN
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar documento", description = "Elimina un documento legal del sistema (solo ADMIN)")
    public ResponseEntity<ApiResponse<Void>> deleteDocument(@PathVariable Long id) {
        documentService.deleteDocument(id);
        return ResponseEntity.ok(ApiResponse.success("Documento eliminado exitosamente"));
    }
}
