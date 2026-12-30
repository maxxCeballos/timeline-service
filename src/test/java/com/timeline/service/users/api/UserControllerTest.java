package com.timeline.service.users.api;

import com.timeline.service.users.domain.User;
import com.timeline.service.users.use_case.ports.in.UserUC;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import java.util.UUID;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(controllers = UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvcTester mockMvcTester;

    @MockitoBean
    private UserUC userUC;

    @Test
    void whenAllOk_thenCreateUser_shouldReturnCreated() {
        // ARRANGE
        String requestBody = """
           {
               "email": "siva@gmail.com",
               "password": "secret",
               "username": "Siva"
           }
       """;

        User userMock = new User(UUID.fromString("26bf0a3f-6b28-41da-907c-caf03dd6f44b"), "Siva", "siva@gmail.com", "secret");

        when(userUC.createUser(any(), any(), any())).thenReturn(userMock);

        // ACT
        MvcTestResult testResult = mockMvcTester
                .post()
                .uri("/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody)
                .exchange();

        // ASSERT
        assertThat(testResult)
                .hasStatus(HttpStatus.CREATED)
                .bodyJson()
                .isLenientlyEqualTo("""
           {
           "id": "26bf0a3f-6b28-41da-907c-caf03dd6f44b",
              "username": "Siva",
              "email": "siva@gmail.com"
           }
         """);
    }
}
