package com.test.demo;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.test.demo.TrafficLightController.TrafficLight;

public class TrafficLightControllerTest {

	@Before
	public void setUp() throws Exception {
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void test() {
		TrafficLightController controller  = new TrafficLightController();
		controller.start();
		
	}

}
