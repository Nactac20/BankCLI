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
class FriendshipControllerSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createFriendship_Unauthorized_Returns401() throws Exception {
        mockMvc.perform(post("/api/friendships")
                        .contentType("application/json")
                        .content("{\"id\":1,\"kittiesId\":1,\"friendId\":2}"))
                .andExpect(status().isUnauthorized());
    }
}