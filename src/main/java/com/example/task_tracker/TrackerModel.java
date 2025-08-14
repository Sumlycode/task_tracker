package com.example.task_tracker;

import lombok.Data;

import java.util.Date;

@Data
public class TrackerModel {
    private Long id;
    private String description;
    private String status; //done in-progress todo
    private Date createAt;
    private Date updateAt;
}
