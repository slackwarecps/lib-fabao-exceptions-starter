package br.com.fabioalvaro.bffs.exceptions;

import br.com.fabioalvaro.bffs.exceptions.annotation.GestaoDeExcecao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class FabaoExceptionsTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGenericException() throws Exception {
        mockMvc.perform(get("/test/generic"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("Internal Server Error"))
                .andExpect(jsonPath("$.message").value("Erro genérico inesperado"));
    }

    @Test
    public void testBusinessException() throws Exception {
        mockMvc.perform(get("/test/business"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.error").value("Business Exception"))
                .andExpect(jsonPath("$.message").value("Regra de negócio violada"));
    }

    @SpringBootApplication
    @GestaoDeExcecao
    @RestController
    static class TestApp {
        public static void main(String[] args) {
            SpringApplication.run(TestApp.class, args);
        }

        @GetMapping("/test/generic")
        public void throwGeneric() throws Exception {
            throw new Exception("Erro genérico inesperado");
        }

        @GetMapping("/test/business")
        public void throwBusiness() {
            throw new BusinessException(422, "CampoX", "Regra de negócio violada");
        }
    }
}
