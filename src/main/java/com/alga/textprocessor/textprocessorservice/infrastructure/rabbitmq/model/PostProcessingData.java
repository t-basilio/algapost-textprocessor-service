package com.alga.textprocessor.textprocessorservice.infrastructure.rabbitmq.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class PostProcessingData {
    UUID postId;
    Long wordCount;
    BigDecimal calculatedValue;
}
