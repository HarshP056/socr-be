package com.smartdocs.dto.openai;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MatchedGR {

    @JsonProperty("grNo")
    private String grNo;

    @JsonProperty("grItemNo")
    private String grItemNo;

    @JsonProperty("qty")
    private double qty;

    @Override
    public String toString() {
        return "MatchedGR [grNo=" + grNo + ", grItemNo=" + grItemNo + ", qty=" + qty + ",]";
    }
}
