package com.carloscartagena.legalapi.service;

import com.carloscartagena.legalapi.dto.ContractDTO;
import com.carloscartagena.legalapi.exception.ResourceNotFoundException;
import com.carloscartagena.legalapi.model.Contract;
import com.carloscartagena.legalapi.model.User;
import com.carloscartagena.legalapi.repository.ContractRepository;
import com.carloscartagena.legalapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de contratos legales.
 * Proporciona operaciones CRUD y lógica de negocio para contratos.
 * Gestiona el ciclo de vida completo de un contrato desde borrador hasta finalización.
 *
 * @author Carlos Cartagena Álvarez
 */
@Service
@RequiredArgsConstructor
public class ContractService {

    private final ContractRepository contractRepository;
    private final UserRepository userRepository;

    /**
     * Obtiene todos los contratos del sistema.
     *
     * @return lista de contratos en formato DTO
     */
    @Transactional(readOnly = true)
    public List<ContractDTO> getAllContracts() {
        return contractRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene un contrato por su ID.
     *
     * @param id identificador del contrato
     * @return contrato en formato DTO
     * @throws ResourceNotFoundException si no se encuentra el contrato
     */
    @Transactional(readOnly = true)
    public ContractDTO getContractById(Long id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrato", "id", id));
        return mapToDTO(contract);
    }

    /**
     * Obtiene contratos por ID de abogado responsable.
     *
     * @param lawyerId identificador del abogado
     * @return lista de contratos del abogado
     */
    @Transactional(readOnly = true)
    public List<ContractDTO> getContractsByLawyer(Long lawyerId) {
        return contractRepository.findByLawyerId(lawyerId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene contratos por tipo.
     *
     * @param contractType tipo de contrato
     * @return lista de contratos del tipo especificado
     */
    @Transactional(readOnly = true)
    public List<ContractDTO> getContractsByType(Contract.ContractType contractType) {
        return contractRepository.findByContractType(contractType)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Crea un nuevo contrato.
     *
     * @param contractDTO datos del nuevo contrato
     * @return contrato creado en formato DTO
     */
    @Transactional
    public ContractDTO createContract(ContractDTO contractDTO) {
        Contract contract = Contract.builder()
                .title(contractDTO.getTitle())
                .description(contractDTO.getDescription())
                .content(contractDTO.getContent())
                .contractType(contractDTO.getContractType())
                .status(contractDTO.getStatus() != null ? contractDTO.getStatus() : Contract.ContractStatus.BORRADOR)
                .partyA(contractDTO.getPartyA())
                .partyB(contractDTO.getPartyB())
                .amount(contractDTO.getAmount())
                .currency(contractDTO.getCurrency() != null ? contractDTO.getCurrency() : "BOB")
                .startDate(contractDTO.getStartDate())
                .endDate(contractDTO.getEndDate())
                .signatureDate(contractDTO.getSignatureDate())
                .specialClauses(contractDTO.getSpecialClauses())
                .build();

        // Asignar abogado si se proporciona
        if (contractDTO.getLawyerId() != null) {
            User lawyer = userRepository.findById(contractDTO.getLawyerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Abogado", "id", contractDTO.getLawyerId()));
            contract.setLawyer(lawyer);
        }

        Contract savedContract = contractRepository.save(contract);
        return mapToDTO(savedContract);
    }

    /**
     * Actualiza un contrato existente.
     *
     * @param id          identificador del contrato a actualizar
     * @param contractDTO nuevos datos del contrato
     * @return contrato actualizado en formato DTO
     */
    @Transactional
    public ContractDTO updateContract(Long id, ContractDTO contractDTO) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrato", "id", id));

        contract.setTitle(contractDTO.getTitle());
        contract.setDescription(contractDTO.getDescription());
        contract.setContent(contractDTO.getContent());
        contract.setContractType(contractDTO.getContractType());
        contract.setPartyA(contractDTO.getPartyA());
        contract.setPartyB(contractDTO.getPartyB());
        contract.setAmount(contractDTO.getAmount());
        contract.setStartDate(contractDTO.getStartDate());
        contract.setEndDate(contractDTO.getEndDate());
        contract.setSignatureDate(contractDTO.getSignatureDate());
        contract.setSpecialClauses(contractDTO.getSpecialClauses());

        if (contractDTO.getStatus() != null) {
            contract.setStatus(contractDTO.getStatus());
        }

        if (contractDTO.getCurrency() != null) {
            contract.setCurrency(contractDTO.getCurrency());
        }

        if (contractDTO.getLawyerId() != null) {
            User lawyer = userRepository.findById(contractDTO.getLawyerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Abogado", "id", contractDTO.getLawyerId()));
            contract.setLawyer(lawyer);
        }

        Contract updatedContract = contractRepository.save(contract);
        return mapToDTO(updatedContract);
    }

    /**
     * Elimina un contrato por su ID.
     *
     * @param id identificador del contrato a eliminar
     */
    @Transactional
    public void deleteContract(Long id) {
        if (!contractRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contrato", "id", id);
        }
        contractRepository.deleteById(id);
    }

    /**
     * Convierte una entidad Contract a DTO.
     */
    private ContractDTO mapToDTO(Contract contract) {
        return ContractDTO.builder()
                .id(contract.getId())
                .title(contract.getTitle())
                .description(contract.getDescription())
                .content(contract.getContent())
                .contractType(contract.getContractType())
                .status(contract.getStatus())
                .partyA(contract.getPartyA())
                .partyB(contract.getPartyB())
                .amount(contract.getAmount())
                .currency(contract.getCurrency())
                .startDate(contract.getStartDate())
                .endDate(contract.getEndDate())
                .signatureDate(contract.getSignatureDate())
                .lawyerId(contract.getLawyer() != null ? contract.getLawyer().getId() : null)
                .specialClauses(contract.getSpecialClauses())
                .createdAt(contract.getCreatedAt())
                .build();
    }
}
