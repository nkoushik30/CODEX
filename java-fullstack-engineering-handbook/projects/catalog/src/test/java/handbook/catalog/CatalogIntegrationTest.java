package handbook.catalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "CATALOG_WRITE_TOKEN=synthetic-test-token-for-local-tests-only")
@AutoConfigureMockMvc
class CatalogIntegrationTest {
    @Autowired MockMvc mvc;

    @Test void readsSeedAndRejectsInvalidLimit() throws Exception {
        mvc.perform(get("/api/items")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());
        mvc.perform(get("/api/items/NOTE-1")).andExpect(status().isOk()).andExpect(jsonPath("$.sku").value("NOTE-1"));
        mvc.perform(get("/api/items?limit=0")).andExpect(status().isBadRequest());
        mvc.perform(get("/api/items/DOES-NOT-EXIST")).andExpect(status().isNotFound());
    }

    @Test void enforcesWriteAuthenticationAndValidation() throws Exception {
        mvc.perform(post("/api/items").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isUnauthorized());
        mvc.perform(post("/api/items").header("Authorization", "Bearer incorrect").contentType(MediaType.APPLICATION_JSON)
                .content("{}")).andExpect(status().isUnauthorized());
        mvc.perform(write("/api/items", "{}")).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_INPUT"));
    }

    @Test void persistsAndRejectsDuplicate() throws Exception {
        String input = """
                {"sku":"BOOK-TEST","name":"Notebook","price":5.25,"stock":2}
                """;
        mvc.perform(write("/api/items", input)).andExpect(status().isCreated());
        mvc.perform(write("/api/items", input)).andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("STATE_CONFLICT"));
        mvc.perform(get("/api/items/BOOK-TEST")).andExpect(status().isOk()).andExpect(jsonPath("$.stock").value(2));
    }

    @Test void enforcesNonnegativeStock() throws Exception {
        String input = """
                {"sku":"PEN-TEST","name":"Pen","price":1.25,"stock":2}
                """;
        mvc.perform(write("/api/items", input)).andExpect(status().isCreated());
        mvc.perform(write("/api/items/PEN-TEST/reservations", "{\"quantity\":2}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.stock").value(0));
        mvc.perform(write("/api/items/PEN-TEST/reservations", "{\"quantity\":1}"))
                .andExpect(status().isConflict());
        mvc.perform(get("/api/items/PEN-TEST")).andExpect(status().isOk()).andExpect(jsonPath("$.stock").value(0));
    }

    private MockHttpServletRequestBuilder write(String path, String input) {
        return post(path).header("Authorization", "Bearer synthetic-test-token-for-local-tests-only")
                .contentType(MediaType.APPLICATION_JSON).content(input);
    }
}
