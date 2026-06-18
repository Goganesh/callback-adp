package ru.unicredit.callbackadapter.config;

import com.fasterxml.jackson.databind.json.JsonMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonConfig {

	@Bean
	JsonMapper jsonMapper() {
		return JsonMapper.builder()
				.findAndAddModules()
				.build();
	}
}
