package com.carloscartagena.legalapi.repository;

import com.carloscartagena.legalapi.model.LegalDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Documento Legal.
 * Proporciona métodos de acceso a datos para la gestión de documentos jurídicos.
 *
 * @author Carlos Cartagena Álvarez
 */
@Repository
public interface LegalDocumentRepository extends JpaRepository<LegalDocument, Long> {

    /**
     * Busca documentos por ID de cliente.
     *
     * @param clientId identificador del cliente
     * @return lista de documentos del cliente
     */
    List<LegalDocument> findByClientId(Long clientId);

    /**
     * Busca documentos por ID de abogado asignado.
     *
     * @param lawyerId identificador del abogado
     * @return lista de documentos asignados al abogado
     */
    List<LegalDocument> findByLawyerId(Long lawyerId);

    /**
     * Busca documentos por tipo de documento.
     *
     * @param documentType tipo de documento legal
     * @return lista de documentos del tipo especificado
     */
    List<LegalDocument> findByDocumentType(LegalDocument.DocumentType documentType);

    /**
     * Busca documentos por estado.
     *
     * @param status estado del documento
     * @return lista de documentos en el estado especificado
     */
    List<LegalDocument> findByStatus(LegalDocument.DocumentStatus status);

    /**
     * Busca documentos por número de expediente.
     *
     * @param caseNumber número de expediente
     * @return lista de documentos con el expediente indicado
     */
    List<LegalDocument> findByCaseNumber(String caseNumber);
}
