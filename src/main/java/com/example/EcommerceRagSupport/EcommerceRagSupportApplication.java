package com.example.EcommerceRagSupport;

import java.io.File;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EcommerceRagSupportApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceRagSupportApplication.class, args);
	}

	@Bean
	SimpleVectorStore vectorStore(EmbeddingModel embeddingModel) {
		SimpleVectorStore store = SimpleVectorStore.builder(embeddingModel).build();
		File storeFile = new File("vectorstore.json");
		if (storeFile.exists()) {
			store.load(storeFile);
		}
		return store;
	}

}
