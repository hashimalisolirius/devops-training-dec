package com.example.devops.training;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class HelloControllerTest {

	private MockMvc mockMvc;
	private HelloController helloController;

	@BeforeEach
	void setUp() {
		helloController = new HelloController();
		mockMvc = MockMvcBuilders.standaloneSetup(helloController).build();
	}

	@Test
	void shouldReturnHelloWorldDirectly() {
		assertEquals("Hello, World!", helloController.hello());
	}

	@Test
	void shouldReturnHelloWorldOnRootPath() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().string("Hello, World!"));
	}

	@Test
	void shouldReturnHelloWorldOnHelloPath() throws Exception {
		mockMvc.perform(get("/hello"))
				.andExpect(status().isOk())
				.andExpect(content().string("Hello, World!"));
	}
}
