package com.test.demo;

import com.test.demo.TrafficLightController.TrafficLight;

public class TrafficLightController {

	// Define an enum for the traffic light states
	public enum TrafficLight {
		RED("Stop", 5000), // Red light with its message and duration in milliseconds
		YELLOW("Ready", 2000), // Yellow light
		GREEN("Go", 5000); // Green light

		private final String action;
		private final int duration;

		TrafficLight(String action, int duration) {
			this.action = action;
			this.duration = duration;
		}

		public String getAction() {
			return action;
		}

		public int getDuration() {
			return duration;
		}
	}

	public void start() {
		TrafficLight[] lights = TrafficLight.values();
		int currentIndex = 0;
		while (true) {
			TrafficLight currentLight = lights[currentIndex];

			System.out.println("The light is " + currentLight.name() + ". Action: " + currentLight.getAction() + ".");

			try {
				// Pause the program for the duration of the current light
				Thread.sleep(currentLight.getDuration());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			// Move to the next light in the sequence, looping back to the start if
			// necessary
			currentIndex = (currentIndex + 1) % lights.length;
		}
	}

	public void stop() {

	}

	public void resume() {

	}

	public void pause() {

	}
}
