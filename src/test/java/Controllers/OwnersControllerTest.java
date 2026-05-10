package Controllers;

import fluffy_city.Services.OwnersService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import fluffy_city.SpApplication;

@SpringBootTest(classes = SpApplication.class)
@AutoConfigureMockMvc
class OwnersControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OwnersService ownersService;

    @Test
    @WithMockUser(roles = "ADMIN")
    void getAllOwners_Admin_Success() throws Exception {
        mockMvc.perform(get("/api/owners"))
                .andExpect(status().isOk());

        verify(ownersService, times(1)).getAll();
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createOwner_Admin_Success() throws Exception {
        mockMvc.perform(post("/api/owners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ownerName\":\"John\"}"))
                .andExpect(status().isOk());

        verify(ownersService, times(1)).create(any());
    }
}