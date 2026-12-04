package net.walseth.ecommerce.customer

import io.kotest.core.spec.style.DescribeSpec
import net.walseth.ecommerce.customer.config.PostgresTextcontainerConfig
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.test.context.ActiveProfiles

@SpringBootTest
@Import(PostgresTextcontainerConfig::class)
@ActiveProfiles("test")
class CustomerApplicationTests: DescribeSpec({
    describe("Context loads") {}
})
