package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testAddition() {
		int a = 5;
		int b = 10;
		int expectedSum = 15;
		int actualSum = a + b;
		assert actualSum == expectedSum : "Expected " + expectedSum + " but got " + actualSum;
	}

}
