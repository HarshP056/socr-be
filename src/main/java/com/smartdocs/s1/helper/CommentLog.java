package com.smartdocs.s1.helper;

import lombok.Data;

import java.time.ZonedDateTime;

@Data
public class CommentLog {

    private String comment;
    private ZonedDateTime dateTime;
    private String userEmail;
    private String previousStatus;
    private String newStatus;
    private boolean workFlow;
}
