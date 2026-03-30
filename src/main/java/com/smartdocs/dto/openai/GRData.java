package com.smartdocs.dto.openai;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class GRData {

    @JsonProperty("invLineId")
    private String invLineId;

    @JsonProperty("poItem")
    private String poItem;

    @JsonProperty("matchType")
    private String matchType;

    @JsonProperty("matchedGRs")
    private List<MatchedGR> matchedGRs;

    @JsonProperty("matchFailureReason")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String matchFailureReason;

    @Override
    public String toString() {
        return "GRData [invLineId=" + invLineId + ", poItem=" + poItem + ", matchType=" + matchType + ", matchedGRs="
                + matchedGRs + ",]";
    }
}
