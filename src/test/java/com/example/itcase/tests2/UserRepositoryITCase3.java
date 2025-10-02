package com.example.itcase.tests2;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.itcase.AbstractIntegrationTest;
import com.example.itcase.User;
import com.example.itcase.UserRepository;

class UserRepositoryITCase3 extends AbstractIntegrationTest {

	private static final String EMAIL = "peter@example.com";
	private static final String NAME = "peter";
	@Autowired
	private UserRepository userRepository;

	@Test
	void saveAndFindUser() {
		User u = User.builder().username(NAME).email(EMAIL).build();

		userRepository.save(u);

		assertThat(userRepository.findByUsername(NAME)).isPresent().get().extracting(User::getEmail).isEqualTo(EMAIL);
	}

	@Test
	void dontFindUser() {
		assertThat(userRepository.findByUsername(NAME)).isNotPresent();
	}
}
