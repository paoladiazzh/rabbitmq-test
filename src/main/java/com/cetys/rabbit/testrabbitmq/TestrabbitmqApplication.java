package com.cetys.rabbit.testrabbitmq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Arrays;

@SpringBootApplication
public class TestrabbitmqApplication {

	public static void main(String[] args) throws Exception {
		SpringApplication.run(TestrabbitmqApplication.class, args);
		System.out.println("hello world");

		if (args.length == 0 || Arrays.asList(args).contains("receiver")) {
			Receiver receiver = new Receiver("test_messages");
			receiver.receiveMessage();
		}

		if (args.length == 0 || Arrays.asList(args).contains("listener")) {
			Receiver receiver = new Receiver("test_messages");
			receiver.subscribeMessage();
		}

		if (args.length == 0 || Arrays.asList(args).contains("sender")) {
			try {
				Sender sender = new Sender("test_messages");
				sender.sendMessage("Hello world!");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		if (args.length == 0 || Arrays.asList(args).contains("publisher")) {
			try {
				Sender sender = new Sender("test_messages");
				sender.publishMessage("Hello world in Publish!");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}