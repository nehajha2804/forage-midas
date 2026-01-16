package com.jpmc.midascore.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.jpmc.midascore.foundation.Transaction;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


    @Component
    public class TransactionListener{

        @KafkaListener(
                topics ="${midas.kafka.topic}",
                groupId = "$midas-core-group"
        )

        public void listen(Transaction transaction){
            System.out.println("Received Transaction");
            System.out.println("Amount = " + transaction.getAmount());
        }
    }

