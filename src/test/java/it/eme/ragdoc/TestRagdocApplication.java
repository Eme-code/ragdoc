package it.eme.ragdoc;

import org.springframework.boot.SpringApplication;

public class TestRagdocApplication {

	public static void main(String[] args) {
		SpringApplication.from(RagdocApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
