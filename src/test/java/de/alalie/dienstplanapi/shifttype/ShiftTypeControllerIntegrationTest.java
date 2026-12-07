
package de.alalie.dienstplanapi.shifttype;

import de.alalie.dienstplanapi.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class ShiftTypeControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void create_returns201_andSavedShiftType() throws Exception {
        String json = """
                {
                  "name": "Frühdienst",
                  "abbreviation": "FD",
                  "defaultStart": "06:00",
                  "defaultEnd": "14:00"
                }
                """;

        mockMvc.perform(post("/api/shift-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    void create_returns400_whenStartEqualsEnd() throws Exception {
        String json = """
                {
                
                  "name": "Frühdienst",
                  "abbreviation": "TEST",
                  "defaultStart": "08:00",
                  "defaultEnd": "08:00"
                }
                """;

        mockMvc.perform(post("/api/shift-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Start time and end time must not be equal"));
    }

    @Test
    void create_returns409_whenAbbreviationExists() throws Exception {
        String json = """
                {
                  "name": "Frühdienst",
                  "abbreviation": "NIGHT",
                  "defaultStart": "22:00",
                  "defaultEnd": "06:00"
                }
                """;

        // First request: should succeed
        mockMvc.perform(post("/api/shift-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());

        // Second request: same abbreviation, should fail
        mockMvc.perform(post("/api/shift-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").exists());
    }
}
