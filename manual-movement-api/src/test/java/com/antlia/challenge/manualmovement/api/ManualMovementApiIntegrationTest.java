package com.antlia.challenge.manualmovement.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ManualMovementApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldListSeededProducts() throws Exception {
        mockMvc.perform(get("/api/products"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(3))
            .andExpect(jsonPath("$[0].code").value("P001"))
            .andExpect(jsonPath("$[1].code").value("P002"))
            .andExpect(jsonPath("$[2].code").value("P003"));
    }

    @Test
    void shouldListCosifsForProduct() throws Exception {
        mockMvc.perform(get("/api/products/P001/cosifs"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].productCode").value("P001"))
            .andExpect(jsonPath("$[0].displayLabel").value("COSIF000001 - (CL0001)"));
    }

    @Test
    void shouldReturnNotFoundWhenProductDoesNotExist() throws Exception {
        mockMvc.perform(get("/api/products/XXXX/cosifs"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message").value("Product not found for code XXXX"))
            .andExpect(jsonPath("$.path").value("/api/products/XXXX/cosifs"));
    }

    @Test
    void shouldListSeededManualMovements() throws Exception {
        mockMvc.perform(get("/api/manual-movements"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void shouldCreateManualMovement() throws Exception {
        String requestBody = """
            {
              "month": 2,
              "year": 2019,
              "productCode": "P001",
              "cosifCode": "COSIF000002",
              "description": "Movimento de teste",
              "amount": 123.45
            }
            """;

        mockMvc.perform(
                post("/api/manual-movements")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody)
            )
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.month").value(2))
            .andExpect(jsonPath("$.year").value(2019))
            .andExpect(jsonPath("$.launchNumber").value(1))
            .andExpect(jsonPath("$.productCode").value("P001"))
            .andExpect(jsonPath("$.cosifCode").value("COSIF000002"))
            .andExpect(jsonPath("$.username").value("TESTE"))
            .andExpect(jsonPath("$.amount").value(123.45));
    }

    @Test
    void shouldReturnValidationErrorsForInvalidMovementRequest() throws Exception {
        String requestBody = """
            {
              "month": 0,
              "year": 0,
              "productCode": "",
              "cosifCode": "",
              "description": "",
              "amount": 0
            }
            """;

        mockMvc.perform(
                post("/api/manual-movements")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody)
            )
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message").value("Request validation failed"))
            .andExpect(jsonPath("$.fieldErrors.length()").value(6));
    }
}
