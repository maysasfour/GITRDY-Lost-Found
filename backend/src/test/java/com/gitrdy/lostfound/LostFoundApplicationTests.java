package com.gitrdy.lostfound;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "POSTGRES_PORT=5432",
    "POSTGRES_DB=lostfound_test",
    "POSTGRES_USER=test",
    "POSTGRES_PASSWORD=test"
})
class LostFoundApplicationTests {
    @Test
    void contextLoads() {
        // Spring must initialize without a running PostgreSQL instance.
    }
}
