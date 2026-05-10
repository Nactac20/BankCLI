package Controllers;

import fluffy_city.Services.KittiesService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import fluffy_city.SpApplication;

@SpringBootTest(classes = SpApplication.class)
@AutoConfigureMockMvc
class KittiesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KittiesService kittiesService;

    @Test
    @WithMockUser(roles = "USER")
    void getFilteredKitties_UserAccess_Success() throws Exception {
        when(kittiesService.findFilteredKitties(any(), any(), any(), any(), any()))
                .thenReturn(new PageImpl<>(Collections.emptyList()));

        mockMvc.perform(get("/api/kitties"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "owner", roles = "USER")
    void createKitty_Owner_Success() throws Exception {
        when(kittiesService.isOwner(anyLong(), anyString())).thenReturn(true);

        mockMvc.perform(post("/api/kitties")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ownerId\":1,\"name\":\"Whiskers\"}"))
                .andExpect(status().isOk());
    }
}