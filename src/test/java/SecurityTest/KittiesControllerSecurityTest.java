package SecurityTest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import fluffy_city.SpApplication;

@SpringBootTest(classes = SpApplication.class)
@AutoConfigureMockMvc
class KittiesControllerSecurityTest {

    @Autowired
    private MockMvc mockMvc;


    @Test
    @WithMockUser(roles = "USER")
    void getKitties_UserAccess_Success() throws Exception {
        mockMvc.perform(get("/api/kitties"))
                .andExpect(status().isOk());
    }

    @Test
    void deleteKitty_Unauthenticated_Unauthorized() throws Exception {
        mockMvc.perform(delete("/api/kitties/1"))
                .andExpect(status().isUnauthorized());
    }
}