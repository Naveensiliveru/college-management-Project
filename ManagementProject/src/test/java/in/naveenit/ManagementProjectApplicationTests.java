package in.naveenit;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootTest
@EntityScan("in.naveenit.entity")
@EnableJpaRepositories("in.naveenit.repo")
class ManagementProjectApplicationTests {

	@Test
	void contextLoads() {
	}

}
