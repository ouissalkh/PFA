package ma.optitime.backend.testUnitaire.controller;
import com.fasterxml.jackson.databind.ObjectMapper;
import ma.optitime.backend.controller.MajorController;
import ma.optitime.backend.dto.request.MajorRequest;
import ma.optitime.backend.dto.response.MajorResponse;
import ma.optitime.backend.exception.MajorNotFoundException;
import ma.optitime.backend.exception.GlobalExceptionHandler;
import ma.optitime.backend.service.IMajorService;
import ma.optitime.backend.service.MajorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Unit tests for MajorController.
 *
 * @WebMvcTest    : charge uniquement la couche Web (Controller + MockMvc)
 *                  sans démarrer le serveur réel ni charger le contexte Spring complet.
 *
 * @MockitoBean   : FIX 2 — remplace @MockBean (déprécié depuis Spring Boot 3.4.0)
 *                  Injecte un faux service Mockito dans le contexte Spring.
 *
 * @Import(...)   : importe GlobalExceptionHandler pour que les exceptions
 *                  soient correctement mappées en codes HTTP (ex: 404, 400).
 *                  Sans cela, toute exception non gérée retourne 500.
 */
@WebMvcTest(controllers = MajorController.class)
@Import(GlobalExceptionHandler.class)
public class MajorControllerUnitTest {

    // MockMvc simule les requêtes HTTP sans démarrer un vrai serveur
    @Autowired
    private MockMvc mockMvc;

    // ObjectMapper sérialise/désérialise les objets Java ↔ JSON
    @Autowired
    private ObjectMapper objectMapper;

    // FIX 2 : @MockitoBean remplace @MockBean (déprécié depuis Spring Boot 3.4.0)
    @MockitoBean
    private MajorService majorService;

    @MockitoBean
    private IMajorService iMajorService;

    // ─── Données réutilisables ────────────────────────────────────────────────

    private MajorRequest majorRequest;
    private MajorResponse majorResponse;

    @BeforeEach
    void setUp() {
        majorRequest = new MajorRequest("Computer Science", "GI", 1L);
        majorResponse = new MajorResponse(1L, "Computer Science", "GI", "Science");
    }

    // =========================================================================
    // TEST 1 : GET /api/majors → retourne la liste de tous les majors
    // =========================================================================
    @Test
    void getAllMajors_shouldReturn200WithListOfMajors() throws Exception {

        // ARRANGE
        when(majorService.getAllMajors()).thenReturn(List.of(majorResponse));

        // ACT + ASSERT
        mockMvc.perform(get("/api/majors")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].id").value(1L))
                .andExpect(jsonPath("$.data[0].name").value("Computer Science"))
                .andExpect(jsonPath("$.data[0].code").value("GI"))
                .andExpect(jsonPath("$.data[0].departementName").value("Science"));

        verify(majorService, times(1)).getAllMajors();
    }

    // =========================================================================
    // TEST 2 : POST /api/majors → crée un major et retourne 201 CREATED
    // =========================================================================
    @Test
    void createMajor_shouldReturn201WhenRequestIsValid() throws Exception {

        // ARRANGE
        when(majorService.create(any(MajorRequest.class))).thenReturn(majorResponse);

        // ACT + ASSERT
        mockMvc.perform(post("/api/majors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(majorRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Major Created Successfully"))
                .andExpect(jsonPath("$.data.name").value("Computer Science"))
                .andExpect(jsonPath("$.data.code").value("GI"));

        verify(majorService, times(1)).create(any(MajorRequest.class));
    }

    // =========================================================================
    // TEST 3 : DELETE /api/majors/{id} → supprime un major et retourne 200
    // =========================================================================
    @Test
    void deleteMajor_shouldReturn200WhenIdExists() throws Exception {

        // ARRANGE
        doNothing().when(majorService).deleteById(1L);

        // ACT + ASSERT
        mockMvc.perform(delete("/api/majors/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Major Deleted Successfully"));

        verify(majorService, times(1)).deleteById(1L);
    }

    // =========================================================================
    // TEST 4 : GET /api/majors/id/{id} → retourne un major quand l'id existe
    // =========================================================================
    @Test
    void getMajorById_shouldReturn200WhenIdExists() throws Exception {

        // ARRANGE
        when(majorService.getMajorResponseById(1L)).thenReturn(majorResponse);

        // ACT + ASSERT
        mockMvc.perform(get("/api/majors/id/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Major Found"))
                .andExpect(jsonPath("$.data.id").value(1L))
                .andExpect(jsonPath("$.data.name").value("Computer Science"));

        verify(majorService, times(1)).getMajorResponseById(1L);
    }

    // =========================================================================
    // TEST 5 : GET /api/majors/id/{id} → 404 quand l'id n'existe pas
    // Nécessite @Import(GlobalExceptionHandler.class) sur la classe de test
    // =========================================================================
    @Test
    void getMajorById_shouldReturn404WhenIdNotFound() throws Exception {

        // ARRANGE
        when(majorService.getMajorResponseById(99L))
                .thenThrow(new MajorNotFoundException("Major not found with id: 99"));

        // ACT + ASSERT
        mockMvc.perform(get("/api/majors/id/99"))
                .andExpect(status().isNotFound());

        verify(majorService, times(1)).getMajorResponseById(99L);
    }

    // =========================================================================
    // TEST 6 : GET /api/majors/name/{name} → retourne un major par nom
    // %20 pour encoder l'espace dans l'URL
    // =========================================================================
    @Test
    void getMajorByName_shouldReturn200WhenNameExists() throws Exception {

        // ARRANGE
        when(majorService.getMajorResponseByName("Computer Science"))
                .thenReturn(majorResponse);

        // ACT + ASSERT
        mockMvc.perform(get("/api/majors/name/Computer%20Science"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name").value("Computer Science"));

        verify(majorService, times(1)).getMajorResponseByName("Computer Science");
    }

    // =========================================================================
    // TEST 7 : GET /api/majors/code/{code} → retourne un major par code
    // =========================================================================
    @Test
    void getMajorByCode_shouldReturn200WhenCodeExists() throws Exception {

        // ARRANGE
        when(majorService.getMajorResponseByCode("GI")).thenReturn(majorResponse);

        // ACT + ASSERT
        mockMvc.perform(get("/api/majors/code/GI"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.code").value("GI"));

        verify(majorService, times(1)).getMajorResponseByCode("GI");
    }

    // =========================================================================
    // TEST 8 : PUT /api/majors/{id} → met à jour un major existant
    // =========================================================================
    @Test
    void updateMajor_shouldReturn200WhenUpdateIsSuccessful() throws Exception {

        // ARRANGE
        when(majorService.updateMajor(eq(1L), any(MajorRequest.class)))
                .thenReturn(majorResponse);

        // ACT + ASSERT
        mockMvc.perform(put("/api/majors/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(majorRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Major Updated Successfully"))
                .andExpect(jsonPath("$.data.name").value("Computer Science"))
                .andExpect(jsonPath("$.data.code").value("GI"));

        verify(majorService, times(1)).updateMajor(eq(1L), any(MajorRequest.class));
    }

    // =========================================================================
    // TEST 9 : POST /api/majors avec body invalide → 400 BAD REQUEST
    // Prérequis : MajorRequest doit avoir @NotBlank / @NotNull sur ses champs
    // =========================================================================
    @Test
    void createMajor_shouldReturn400WhenRequestBodyIsInvalid() throws Exception {

        // ARRANGE : body vide → validation @Valid échoue
        String invalidBody = "{}";

        // ACT + ASSERT
        mockMvc.perform(post("/api/majors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidBody))
                .andExpect(status().isBadRequest());

        // Le service ne doit JAMAIS être appelé si la validation échoue
        verify(majorService, never()).create(any(MajorRequest.class));
    }
}
