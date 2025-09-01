package com.consumer.demo.kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
public class CarConsumer {
    @KafkaListener(topics = "carstore-topic", groupId = "carstore-group")
    public void listen(ConsumerRecord<String, String> record, Acknowledgment ack) {
        System.out.println("Mensaje recibido: " + record.value());
        // Procesa el mensaje...
        ack.acknowledge(); // Confirma el offset manualmente
    }
}
