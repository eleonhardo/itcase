package com.example.itcase.tests1;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.example.itcase.AbstractIntegrationTest;
import com.example.itcase.User;
import com.example.itcase.UserRepository;

class UserRepositoryITCase2 extends AbstractIntegrationTest {

	@MockitoBean
	private UserRepository userRepository;

	@Test
	void shouldFindAlice() {
		Map<String, User> map = Map.of(//
				"alice", User.builder().username("alice").email("alice@example.com").build(), //
				"moritz", User.builder().username("moritz").email("moritz@example.com").build());

		when(userRepository.findByUsername(any()))
				.thenAnswer(invocation -> Optional.ofNullable(map.get(invocation.getArgument(0))));

		assertThat(userRepository.findByUsername("alice")).isPresent().get().extracting(User::getEmail)
				.isEqualTo("alice@example.com");
	}

	@Test
	void shouldNotBePresent() {
		assertThat(userRepository.findByUsername("alice")).isNotPresent();
		assertThat(userRepository.findByUsername("moritz")).isNotPresent();
	}
}
