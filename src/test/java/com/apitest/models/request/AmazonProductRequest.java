package com.apitest.models.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AmazonProductRequest {
    
    @JsonProperty("product_name")
    private String productName;
    
    @JsonProperty("product_characteristics")
    private String productCharacteristics;
    
    @JsonProperty("tone_of_voice")
    private String toneOfVoice;
    
    @JsonProperty("language")
    private String language;
    
    @JsonProperty("num_results")
    private Integer numResults;
}
