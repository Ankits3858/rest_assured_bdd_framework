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
public class YouTubeTitlesRequest {
    
    @JsonProperty("video_description")
    private String videoDescription;
    
    @JsonProperty("search_term")
    private String searchTerm;
    
    @JsonProperty("tone_of_voice")
    private String toneOfVoice;
    
    @JsonProperty("language")
    private String language;
    
    @JsonProperty("num_results")
    private Integer numResults;
}
