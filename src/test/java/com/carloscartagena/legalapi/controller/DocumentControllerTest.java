package com.carloscartagena.legalapi.controller;

import com.carloscartagena.legalapi.dto.ApiResponse;
import com.carloscartagena.legalapi.dto.DocumentDTO;
import com.carloscartagena.legalapi.model.LegalDocument;
import com.carloscartagena.legalapi.security.JwtService;
import com.carloscartagena.legalapi.service.DocumentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests unitarios para DocumentController utilizando MockMvc.
 * Verifica el correcto funcionamiento de los endpoints de documentos legales.
 * Utiliza @WebMvcTest para tests de capa web aislados.
 *
 * @author Carlos Cartagena Álvarez
 */
@WebMvcTest(DocumentController.class)
class DocumentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private DocumentService documentService;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    private DocumentDTO documentDTO;
    private List<DocumentDTO> documentList;

    @BeforeEach
    void setUp() {
        // Preparar datos de prueba
        documentDTO = DocumentDTO.builder()
                .id(1L)
                .title("Demanda Civil - Caso 001")
                .description("Demanda por incumplimiento de contrato")
                .content("Contenido de la demanda legal...")
                .documentType(LegalDocument.DocumentType.DEMANDA)
                .status(LegalDocument.DocumentStatus.BORRADOR)
                .caseNumber("EXP-2024-001")
                .court("Juzgado Primero Civil")
                .clientId(1L)
                .lawyerId(2L)
                .createdAt(LocalDateTime.now())
                .build();

        DocumentDTO document2 = DocumentDTO.builder()
                .id(2L)
                .title("Poder Notarial - García")
                .description("Poder amplio y suficiente")
                .documentType(LegalDocument.DocumentType.PODER)
                .status(LegalDocument.DocumentStatus.APROBADO)
                .clientId(3L)
                .lawyerId(2L)
                .createdAt(LocalDateTime.now())
                .build();

        documentList = Arrays.asList(documentDTO, document2);
    }

    @Test
    @DisplayName("GET /documents - Listar todos los documentos (ADMIN)")
    @WithMockUser(roles = "ADMIN")
    void getAllDocuments_AsAdmin_ReturnsDocumentList() throws Exception {
        // Arrange
        when(documentService.getAllDocuments()).thenReturn(documentList);

        // Act & Assert
        mockMvc.perform(get("/documents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.message", is("Documentos obtenidos exitosamente")))
                .andExpect(jsonPath("$.data", hasSize(2)))
                .andExpect(jsonPath("$.data[0].title", is("Demanda Civil - Caso 001")))
                .andExpect(jsonPath("$.data[1].title", is("Poder Notarial - García")));

        verify(documentService, times(1)).getAllDocuments();
    }

    @Test
    @DisplayName("GET /documents - Acceso denegado para rol USER")
    @WithMockUser(roles = "USER")
    void getAllDocuments_AsUser_ReturnsForbidden() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/documents"))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("GET /documents/{id} - Obtener documento por ID")
    @WithMockUser(roles = "LAWYER")
    void getDocumentById_ExistingId_ReturnsDocument() throws Exception {
        // Arrange
        when(documentService.getDocumentById(1L)).thenReturn(documentDTO);

        // Act & Assert
        mockMvc.perform(get("/documents/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.id", is(1)))
                .andExpect(jsonPath("$.data.title", is("Demanda Civil - Caso 001")))
                .andExpect(jsonPath("$.data.documentType", is("DEMANDA")))
                .andExpect(jsonPath("$.data.caseNumber", is("EXP-2024-001")));

        verify(documentService, times(1)).getDocumentById(1L);
    }

    @Test
    @DisplayName("POST /documents - Crear nuevo documento")
    @WithMockUser(roles = "LAWYER")
    void createDocument_ValidData_ReturnsCreated() throws Exception {
        // Arrange
        DocumentDTO newDocument = DocumentDTO.builder()
                .title("Nueva Escritura Pública")
                .description("Escritura de transferencia de inmueble")
                .documentType(LegalDocument.DocumentType.ESCRITURA)
                .clientId(1L)
                .build();

        DocumentDTO savedDocument = DocumentDTO.builder()
                .id(3L)
                .title("Nueva Escritura Pública")
                .description("Escritura de transferencia de inmueble")
                .documentType(LegalDocument.DocumentType.ESCRITURA)
                .status(LegalDocument.DocumentStatus.BORRADOR)
                .clientId(1L)
                .createdAt(LocalDateTime.now())
                .build();

        when(documentService.createDocument(any(DocumentDTO.class))).thenReturn(savedDocument);

        // Act & Assert
        mockMvc.perform(post("/documents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newDocument)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.message", is("Documento creado exitosamente")))
                .andExpect(jsonPath("$.data.id", is(3)))
                .andExpect(jsonPath("$.data.title", is("Nueva Escritura Pública")));

        verify(documentService, times(1)).createDocument(any(DocumentDTO.class));
    }

    @Test
    @DisplayName("POST /documents - Validación de campos obligatorios")
    @WithMockUser(roles = "ADMIN")
    void createDocument_InvalidData_ReturnsBadRequest() throws Exception {
        // Arrange - DTO sin campos obligatorios
        DocumentDTO invalidDocument = DocumentDTO.builder().build();

        // Act & Assert
        mockMvc.perform(post("/documents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDocument)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /documents/{id} - Actualizar documento existente")
    @WithMockUser(roles = "LAWYER")
    void updateDocument_ValidData_ReturnsUpdated() throws Exception {
        // Arrange
        DocumentDTO updateData = DocumentDTO.builder()
                .title("Demanda Civil - Actualizada")
                .description("Descripción actualizada")
                .documentType(LegalDocument.DocumentType.DEMANDA)
                .status(LegalDocument.DocumentStatus.EN_REVISION)
                .clientId(1L)
                .build();

        DocumentDTO updatedDocument = DocumentDTO.builder()
                .id(1L)
                .title("Demanda Civil - Actualizada")
                .description("Descripción actualizada")
                .documentType(LegalDocument.DocumentType.DEMANDA)
                .status(LegalDocument.DocumentStatus.EN_REVISION)
                .clientId(1L)
                .createdAt(LocalDateTime.now())
                .build();

        when(documentService.updateDocument(eq(1L), any(DocumentDTO.class))).thenReturn(updatedDocument);

        // Act & Assert
        mockMvc.perform(put("/documents/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateData)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.message", is("Documento actualizado exitosamente")))
                .andExpect(jsonPath("$.data.title", is("Demanda Civil - Actualizada")));

        verify(documentService, times(1)).updateDocument(eq(1L), any(DocumentDTO.class));
    }

    @Test
    @DisplayName("DELETE /documents/{id} - Eliminar documento (ADMIN)")
    @WithMockUser(roles = "ADMIN")
    void deleteDocument_AsAdmin_ReturnsOk() throws Exception {
        // Arrange
        doNothing().when(documentService).deleteDocument(1L);

        // Act & Assert
        mockMvc.perform(delete("/documents/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.message", is("Documento eliminado exitosamente")));

        verify(documentService, times(1)).deleteDocument(1L);
    }

    @Test
    @DisplayName("DELETE /documents/{id} - Solo ADMIN puede eliminar")
    @WithMockUser(roles = "LAWYER")
    void deleteDocument_AsLawyer_ReturnsForbidden() throws Exception {
        // Act & Assert
        mockMvc.perform(delete("/documents/1"))
                .andExpect(status().isForbidden());

        verify(documentService, never()).deleteDocument(any());
    }

    @Test
    @DisplayName("GET /documents - Sin autenticación retorna 401")
    void getAllDocuments_Unauthenticated_ReturnsUnauthorized() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/documents"))
                .andExpect(status().isUnauthorized());
    }
}
