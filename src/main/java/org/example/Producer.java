package org.example;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class Producer {

    private final RabbitTemplate rabbitTemplate;

    public Producer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(ParsedMessage message) {
        StringBuilder sb = new StringBuilder();
        sb.append(message.getTag()).append(";")
                .append(message.getDate() != null ? message.getDate() : "")
                .append(";")
                .append(message.getParams().size()).append(";");

        message.getParams().forEach((k,v) -> sb.append(k).append("=").append(v).append(";"));
        sb.append("#");

        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.ROUTING_KEY, sb.toString());
    }
}
