package com.carloscartagena.legalapi.repository;

import com.carloscartagena.legalapi.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Contrato.
 * Proporciona métodos de acceso a datos para la gestión de contratos legales.
 *
 * @author Carlos Cartagena Álvarez
 */
@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {

    /**
     * Busca contratos por ID de abogado responsable.
     *
     * @param lawyerId identificador del abogado
     * @return lista de contratos del abogado
     */
    List<Contract> findByLawyerId(Long lawyerId);

    /**
     * Busca contratos por tipo de contrato.
     *
     * @param contractType tipo de contrato
     * @return lista de contratos del tipo especificado
     */
    List<Contract> findByContractType(Contract.ContractType contractType);

    /**
     * Busca contratos por estado.
     *
     * @param status estado del contrato
     * @return lista de contratos en el estado especificado
     */
    List<Contract> findByStatus(Contract.ContractStatus status);

    /**
     * Busca contratos por nombre de la parte A.
     *
     * @param partyA nombre de la parte A
     * @return lista de contratos donde participa la parte A
     */
    List<Contract> findByPartyAContainingIgnoreCase(String partyA);

    /**
     * Busca contratos por nombre de la parte B.
     *
     * @param partyB nombre de la parte B
     * @return lista de contratos donde participa la parte B
     */
    List<Contract> findByPartyBContainingIgnoreCase(String partyB);
}
