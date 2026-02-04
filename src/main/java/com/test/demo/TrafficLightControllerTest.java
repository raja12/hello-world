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
	public void testStart() {
		TrafficLightController controller  = new TrafficLightController();
		controller.start();
	}
	
	@Test
	public void testStop() {
		TrafficLightController controller  = new TrafficLightController();
		controller.stop();
	}
	
	@Test
	public void testPause() {
		TrafficLightController controller  = new TrafficLightController();
		controller.pause();
	}
	
	@Test
	public void testResume() {
		TrafficLightController controller  = new TrafficLightController();
		controller.resume();
	}
	
	@Test
	public void testChangeLightSeq() {
		TrafficLightController controller  = new TrafficLightController();
		controller.changeLightSeq();
	}

}
