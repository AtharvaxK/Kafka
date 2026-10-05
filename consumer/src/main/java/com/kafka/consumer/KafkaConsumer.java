package com.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

//    @KafkaListener(topics = "my-topic" ,groupId = "my-new-group")
//    public void listen1(String message){
//        System.out.println("Message Recieved1: "+message);
//    }

//    @KafkaListener(topics = "my-topic" ,groupId = "my-new-group1")
//    public void listen2(String message){
//        System.out.println("Message Recieved2: "+message);
//    }

    @KafkaListener(topics = "my-topic" ,groupId = "my-new-group2")
    public void listen3(RiderLocation location, Acknowledgment ack){
        System.out.println("Message Recieved3: "+location.getRiderId() +":"+location.getLatitude()+":"+location.getLongitude());
        ack.acknowledge();
    }
}
