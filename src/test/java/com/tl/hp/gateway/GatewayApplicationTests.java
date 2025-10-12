package com.tl.hp.gateway;

import com.tl.hp.gateway.common.ContainersConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@Import(ContainersConfig.class)
class GatewayApplicationTests {

	@Test
	void contextLoads() {
	}

}
