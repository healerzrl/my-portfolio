package com.portfolio.server.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Project {
    private Integer id;
    private String title;
    private String description;
    private String coverImage;
    private String videoUrl;
    private String demoUrl;
    private String githubUrl;
    private String tags;
    private LocalDateTime createdAt;
}
