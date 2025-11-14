package com.alga.textprocessor.textprocessorservice.service;

import com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq.model.PostProcessingInput;
import com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq.model.PostProcessingData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;

import static com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq.RabbitMQConfig.FANOUT_RESULT_EXCHANGE;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostProcessingService {

    public final RabbitTemplate rabbitTemplate;

    public void processPostReading(PostProcessingInput input) {
        long wordCount = Arrays.stream(input.getPostBody().split(" ")).count();

        BigDecimal calculatedValue = BigDecimal.valueOf(wordCount * 0.10)
                .setScale(2, RoundingMode.HALF_UP);

        PostProcessingData payload = PostProcessingData.builder()
                .postId(input.getPostId())
                .wordCount(wordCount)
                .calculatedValue(calculatedValue)
                .build();

        log.info("Posting message to PostService queue: {}", payload);
        rabbitTemplate.convertAndSend(FANOUT_RESULT_EXCHANGE, "", payload);

    }
}
