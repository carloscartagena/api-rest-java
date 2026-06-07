package com.carloscartagena.legalapi.service;

import com.carloscartagena.legalapi.dto.DocumentDTO;
import com.carloscartagena.legalapi.exception.ResourceNotFoundException;
import com.carloscartagena.legalapi.model.LegalDocument;
import com.carloscartagena.legalapi.model.User;
import com.carloscartagena.legalapi.repository.LegalDocumentRepository;
import com.carloscartagena.legalapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de documentos legales.
 * Proporciona operaciones CRUD y lógica de negocio para documentos jurídicos.
 * Incluye búsquedas por cliente, abogado, tipo y estado.
 *
 * @author Carlos Cartagena Álvarez
 */
@Service
@RequiredArgsConstructor
public class DocumentService {

    private final LegalDocumentRepository documentRepository;
    private final UserRepository userRepository;

    /**
     * Obtiene todos los documentos legales del sistema.
     *
     * @return lista de documentos en formato DTO
     */
    @Transactional(readOnly = true)
    public List<DocumentDTO> getAllDocuments() {
        return documentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene un documento legal por su ID.
     *
     * @param id identificador del documento
     * @return documento en formato DTO
     * @throws ResourceNotFoundException si no se encuentra el documento
     */
    @Transactional(readOnly = true)
    public DocumentDTO getDocumentById(Long id) {
        LegalDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Documento", "id", id));
        return mapToDTO(document);
    }

    /**
     * Obtiene documentos por ID de cliente.
     *
     * @param clientId identificador del cliente
     * @return lista de documentos del cliente
     */
    @Transactional(readOnly = true)
    public List<DocumentDTO> getDocumentsByClient(Long clientId) {
        return documentRepository.findByClientId(clientId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene documentos por ID de abogado.
     *
     * @param lawyerId identificador del abogado
     * @return lista de documentos del abogado
     */
    @Transactional(readOnly = true)
    public List<DocumentDTO> getDocumentsByLawyer(Long lawyerId) {
        return documentRepository.findByLawyerId(lawyerId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Crea un nuevo documento legal.
     *
     * @param documentDTO datos del nuevo documento
     * @return documento creado en formato DTO
     */
    @Transactional
    public DocumentDTO createDocument(DocumentDTO documentDTO) {
        User client = userRepository.findById(documentDTO.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "id", documentDTO.getClientId()));

        LegalDocument document = LegalDocument.builder()
                .title(documentDTO.getTitle())
                .description(documentDTO.getDescription())
                .content(documentDTO.getContent())
                .documentType(documentDTO.getDocumentType())
                .status(documentDTO.getStatus() != null ? documentDTO.getStatus() : LegalDocument.DocumentStatus.BORRADOR)
                .caseNumber(documentDTO.getCaseNumber())
                .court(documentDTO.getCourt())
                .client(client)
                .expiresAt(documentDTO.getExpiresAt())
                .build();

        // Asignar abogado si se proporciona
        if (documentDTO.getLawyerId() != null) {
            User lawyer = userRepository.findById(documentDTO.getLawyerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Abogado", "id", documentDTO.getLawyerId()));
            document.setLawyer(lawyer);
        }

        LegalDocument savedDocument = documentRepository.save(document);
        return mapToDTO(savedDocument);
    }

    /**
     * Actualiza un documento legal existente.
     *
     * @param id          identificador del documento a actualizar
     * @param documentDTO nuevos datos del documento
     * @return documento actualizado en formato DTO
     */
    @Transactional
    public DocumentDTO updateDocument(Long id, DocumentDTO documentDTO) {
        LegalDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Documento", "id", id));

        document.setTitle(documentDTO.getTitle());
        document.setDescription(documentDTO.getDescription());
        document.setContent(documentDTO.getContent());
        document.setDocumentType(documentDTO.getDocumentType());
        document.setCaseNumber(documentDTO.getCaseNumber());
        document.setCourt(documentDTO.getCourt());
        document.setExpiresAt(documentDTO.getExpiresAt());

        if (documentDTO.getStatus() != null) {
            document.setStatus(documentDTO.getStatus());
        }

        if (documentDTO.getLawyerId() != null) {
            User lawyer = userRepository.findById(documentDTO.getLawyerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Abogado", "id", documentDTO.getLawyerId()));
            document.setLawyer(lawyer);
        }

        LegalDocument updatedDocument = documentRepository.save(document);
        return mapToDTO(updatedDocument);
    }

    /**
     * Elimina un documento legal por su ID.
     *
     * @param id identificador del documento a eliminar
     */
    @Transactional
    public void deleteDocument(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Documento", "id", id);
        }
        documentRepository.deleteById(id);
    }

    /**
     * Convierte una entidad LegalDocument a DTO.
     */
    private DocumentDTO mapToDTO(LegalDocument document) {
        return DocumentDTO.builder()
                .id(document.getId())
                .title(document.getTitle())
                .description(document.getDescription())
                .content(document.getContent())
                .documentType(document.getDocumentType())
                .status(document.getStatus())
                .caseNumber(document.getCaseNumber())
                .court(document.getCourt())
                .clientId(document.getClient() != null ? document.getClient().getId() : null)
                .lawyerId(document.getLawyer() != null ? document.getLawyer().getId() : null)
                .createdAt(document.getCreatedAt())
                .expiresAt(document.getExpiresAt())
                .build();
    }
}
