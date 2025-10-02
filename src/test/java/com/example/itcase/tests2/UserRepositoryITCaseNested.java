package com.example.itcase.tests2;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.example.itcase.AbstractIntegrationTest;
import com.example.itcase.User;
import com.example.itcase.UserRepository;
import com.example.itcase.UserService;

class UserRepositoryITCaseNested extends AbstractIntegrationTest {

	private static final String EMAIL = "peter@example.com";
	private static final String NAME = "peter";
	@Autowired
	private UserRepository userRepository;

	User u = User.builder().username(NAME).email(EMAIL).build();

	@Nested
	class TestNormal {

		@Autowired
		UserService userService;

		@Test
		void saveAndFindUser() {
			userService.dummyCall("TestNormal");

			userRepository.save(u);

			assertThat(userRepository.findByUsername(NAME)).isPresent().get().extracting(User::getEmail)
					.isEqualTo(EMAIL);
		}

		@Test
		void dontFindUser() {
			assertThat(userRepository.findByUsername(NAME)).isNotPresent();
		}
	}

	@Nested
	@TestInstance(TestInstance.Lifecycle.PER_CLASS) // needed just to log the context hash
	class TestWithMockedBean1 {

		@Autowired
		private ApplicationContext context;

		@BeforeAll
		void printContextHash() {
			// uses the same context as UserRepositoryITCase2 - same beans mocked!
			logContextHash(getClass().getSimpleName(), context);
		}

		@MockitoBean
		private UserRepository userRepository;

		@Autowired
		UserService userService;

		@Test
		void dontFindUser() {
			userService.dummyCall("TestWithMockedBean");
			when(userRepository.findByUsername(any())).thenReturn(Optional.of(u));
			assertThat(userRepository.findByUsername(NAME)).isPresent();
		}
	}

	@Nested
	@TestInstance(TestInstance.Lifecycle.PER_CLASS) // needed just to log the context hash
	class TestWithMockedBean2 {

		@Autowired
		private ApplicationContext context;

		@BeforeAll
		void printContextHash() {
			// uses his own context - mock UserService additionally
			logContextHash(getClass().getSimpleName(), context);
		}

		@MockitoBean
		private UserRepository userRepository;

		@MockitoBean
		UserService userService;

		@Test
		void dontFindUser() {
			userService.dummyCall("TestWithMockedBean");
			when(userRepository.findByUsername(any())).thenReturn(Optional.of(u));
			assertThat(userRepository.findByUsername(NAME)).isPresent();
		}
	}
}
