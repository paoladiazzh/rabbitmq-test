package com.cetys.rabbit.testrabbitmq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TestrabbitmqApplication {

	public static void main(String[] args) throws Exception {
		SpringApplication.run(TestrabbitmqApplication.class, args);
		System.out.println("hello world");

		try {
			Sender sender = new Sender("test_messages");
			sender.sendMessage("Hello world!");
			sender.publishMessage("Hello world in Publish!");
		} catch (Exception e) {
			e.printStackTrace();
		}

		Receiver receiver = new Receiver("test_messages");
		receiver.receiveMessage();

		receiver.subscribeMessage();
	
	}

}
