package com.example.RabbitMQReviseConsumer.consumer;

import com.example.RabbitMQReviseConsumer.dto.StudentDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class StudentConsumer {


    // this is for simple message =======================================

//    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
//    public void consume(String message){
//        System.out.println(message+" message received to consumer side");
//    }


    // this is for JSON message ==========================================

    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
    public void consume(StudentDTO studentDTO){
        System.out.println(studentDTO.toString());
        System.out.println(studentDTO.getCollegeName());
    }
}
