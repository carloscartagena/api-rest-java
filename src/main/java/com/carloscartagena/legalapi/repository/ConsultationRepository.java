package com.carloscartagena.legalapi.repository;

import com.carloscartagena.legalapi.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Consulta.
 * Proporciona métodos de acceso a datos para la gestión de consultas legales.
 *
 * @author Carlos Cartagena Álvarez
 */
@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    /**
     * Busca consultas por ID de cliente.
     *
     * @param clientId identificador del cliente
     * @return lista de consultas del cliente
     */
    List<Consultation> findByClientId(Long clientId);

    /**
     * Busca consultas por ID de abogado asignado.
     *
     * @param lawyerId identificador del abogado
     * @return lista de consultas asignadas al abogado
     */
    List<Consultation> findByLawyerId(Long lawyerId);

    /**
     * Busca consultas por estado.
     *
     * @param status estado de la consulta
     * @return lista de consultas en el estado especificado
     */
    List<Consultation> findByStatus(Consultation.ConsultationStatus status);

    /**
     * Busca consultas por área legal.
     *
     * @param legalArea área del derecho
     * @return lista de consultas del área especificada
     */
    List<Consultation> findByLegalArea(Consultation.LegalArea legalArea);

    /**
     * Busca consultas por prioridad.
     *
     * @param priority nivel de prioridad
     * @return lista de consultas con la prioridad especificada
     */
    List<Consultation> findByPriority(Consultation.Priority priority);
}
