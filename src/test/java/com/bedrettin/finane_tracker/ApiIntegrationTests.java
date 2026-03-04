package com.bedrettin.finane_tracker;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=LEGACY",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false"
})
class ApiIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void accountPutAndPatchWorksWithResponseDto() throws Exception {
        Long accountId = postAndExtractId("/accounts", """
                {
                  "username": "u1",
                  "email": "u1@test.com",
                  "password": "123456"
                }
                """);

        mockMvc.perform(put("/accounts/{id}", accountId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "u1-updated",
                                  "email": "u1-updated@test.com",
                                  "password": "abcdef"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("u1-updated"))
                .andExpect(jsonPath("$.email").value("u1-updated@test.com"))
                .andExpect(jsonPath("$.password").doesNotExist());

        mockMvc.perform(patch("/accounts/{id}", accountId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "email": "u1-patched@test.com"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("u1-patched@test.com"));
    }

    @Test
    void budgetReportSummaryAndMonthlyEndpointsWork() throws Exception {
        Long accountId = postAndExtractId("/accounts", """
                {
                  "username": "report-user",
                  "email": "report-user@test.com",
                  "password": "123456"
                }
                """);

        Long budgetId = postAndExtractId("/budgets", """
                {
                  "ownerId": %d,
                  "title": "Main",
                  "currency": "USD"
                }
                """.formatted(accountId));

        Long incomeCategoryId = postAndExtractId("/categories", """
                {
                  "budgetId": %d,
                  "title": "Salary",
                  "txType": "INCOME",
                  "icon": "cash"
                }
                """.formatted(budgetId));

        Long expenseCategoryId = postAndExtractId("/categories", """
                {
                  "budgetId": %d,
                  "title": "Food",
                  "txType": "EXPENSE",
                  "icon": "fork"
                }
                """.formatted(budgetId));

        postAndExtractId("/transactions", """
                {
                  "budgetId": %d,
                  "categoryId": %d,
                  "amount": 1000.00,
                  "note": "salary"
                }
                """.formatted(budgetId, incomeCategoryId));

        postAndExtractId("/transactions", """
                {
                  "budgetId": %d,
                  "categoryId": %d,
                  "amount": 200.00,
                  "note": "dinner"
                }
                """.formatted(budgetId, expenseCategoryId));

        mockMvc.perform(get("/reports/budgets/{budgetId}/summary", budgetId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalIncome").value(1000.0))
                .andExpect(jsonPath("$.totalExpense").value(200.0))
                .andExpect(jsonPath("$.net").value(800.0));

        mockMvc.perform(get("/reports/budgets/{budgetId}/monthly", budgetId)
                        .param("year", "2026")
                        .param("month", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.year").value(2026))
                .andExpect(jsonPath("$.month").value(3))
                .andExpect(jsonPath("$.totalIncome").value(1000.0))
                .andExpect(jsonPath("$.totalExpense").value(200.0))
                .andExpect(jsonPath("$.net").value(800.0));
    }

    @Test
    void validationErrorReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "",
                                  "email": "not-email",
                                  "password": ""
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("BAD_REQUEST"));
    }

    private Long postAndExtractId(String path, String jsonBody) throws Exception {
        MvcResult result = mockMvc.perform(post(path)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonBody))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode node = objectMapper.readTree(result.getResponse().getContentAsString());
        return node.get("id").asLong();
    }
}
