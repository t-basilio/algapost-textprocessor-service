package com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq.model;

import lombok.Getter;
import java.util.UUID;

@Getter
public class PostProcessingInput {
    UUID postId;
    String postBody;
}
