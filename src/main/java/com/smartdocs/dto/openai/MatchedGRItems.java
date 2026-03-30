package com.smartdocs.dto.openai;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class MatchedGRItems {

    @JsonProperty("matches")
    private List<GRData> matches;

    @Override
    public String toString() {
        return "MatchedGRItems [matches=" + matches + "]";
    }
}
