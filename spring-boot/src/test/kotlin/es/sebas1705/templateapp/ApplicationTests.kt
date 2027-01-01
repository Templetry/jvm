package es.sebas1705.templateapp

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.client.RestTestClient
import org.springframework.test.web.servlet.client.expectBody
import kotlin.test.assertTrue

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class ApplicationTests(@Autowired val rest: RestTestClient) {

    @Test
    fun `healthz responds ok`() {
        assertTrue(get("/healthz").contains("ok"))
    }

    @Test
    fun `hello greets by name`() {
        assertTrue(get("/api/hello/Kotlin").contains("Hello, Kotlin!"))
    }

    private fun get(path: String): String =
        rest.get().uri(path)
            .exchange()
            .expectStatus().isOk
            .expectBody<String>()
            .returnResult()
            .responseBody!!
}
