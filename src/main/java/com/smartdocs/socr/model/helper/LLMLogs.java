package com.smartdocs.socr.model.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class LLMLogs {
    private String logType;
    private String request;
    private String response;
}
