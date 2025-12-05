package com.cetys.rabbit.testrabbitmq;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

public class Receiver {
    String QUEUE_NAME;
    ConnectionFactory connectionFactory;

    public Receiver(String queue) {
        QUEUE_NAME = queue;
        connectionFactory = new ConnectionFactory();
        connectionFactory.setHost("localhost");
        //optional in case we use custom port
        connectionFactory.setPort(5672);
    }

    public void receiveMessage() throws Exception {
        Connection connection = connectionFactory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);

        DeliverCallback deliveryCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println(" [x] Received '" + message + "'");
        };
        channel.basicConsume(QUEUE_NAME, true, deliveryCallback, consumerTag -> { });

    }

    public void subscribeMessage() throws Exception {
        Connection connection = connectionFactory.newConnection();
        Channel channel = connection.createChannel();

        channel.exchangeDeclare(QUEUE_NAME, "faanout");
        String queueName = channel.queueDeclare().getQueue();
        channel.queueBind(queueName, QUEUE_NAME, "");

        DeliverCallback deliveryCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println(" [x] Subscribed '" + message + "'");
        };
        channel.basicConsume(queueName, true, deliveryCallback, consumerTag -> { });
    }
}