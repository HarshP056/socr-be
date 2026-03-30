package com.smartdocs.socr.model;

import com.smartdocs.socr.model.helper.LLMLogs;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "llmData")
public class LLMData {

    @Id
    private String requestId;
    private List<LLMLogs> llmLogs;
}
