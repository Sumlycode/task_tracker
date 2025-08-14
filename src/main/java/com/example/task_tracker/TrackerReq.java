package com.example.task_tracker;

import lombok.Data;

@Data
public class TrackerReq {
    private Long id;
    private String description;
    private String status;
}
