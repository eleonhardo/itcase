package com.example.itcase;

import org.springframework.stereotype.Service;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class UserService {
	public void dummyCall(String text) {
		LOG.info("call dummy..." + text);
	};
}
