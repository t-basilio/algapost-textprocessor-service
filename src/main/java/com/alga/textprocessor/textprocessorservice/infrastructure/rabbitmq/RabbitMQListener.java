package com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq;

import com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq.model.PostProcessingInput;
import com.alga.textprocessor.textprocessorservice.service.PostProcessingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.UUID;

import static com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq.RabbitMQConfig.QUEUE_PROCESSING;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitMQListener {

    private final PostProcessingService service;

    @RabbitListener(queues = QUEUE_PROCESSING)
    public void handle(@Payload PostProcessingInput postProcessingInput) {
        UUID postId = postProcessingInput.getPostId();
        String postBody = postProcessingInput.getPostBody();

        log.info("Post received for processing: postId: {}, postBody: {}",
                postId, postBody.substring(0, 20).concat("..."));

        service.processPostReading(postProcessingInput);
    }
}
