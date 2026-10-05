package com.kafka.producer;

import jakarta.annotation.PostConstruct;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api")
public class KafkaProducer {

    private final KafkaTemplate<String, RiderLocation> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String,RiderLocation>kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }

    @PostConstruct
    public void init() {
        kafkaTemplate.getProducerFactory().createProducer().close();
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody RiderLocation riderLocation){
        String key=riderLocation.getRiderId();

        CompletableFuture<SendResult<String,RiderLocation>>future=
        kafkaTemplate.send("my-topic",key,riderLocation);

        future.whenComplete((result,ex)->{
            if(ex==null){
                System.out.println("Sent Rider ["+key+"] to partition :"+result.getRecordMetadata().partition()
                +"with offset : "+result.getRecordMetadata().offset());
            }
            else {
                System.out.println("Unable to get the rider ["+key+"] due to "+ex.getMessage());
            }
        });

        return "Message sent : "+riderLocation.toString();
    }
}
