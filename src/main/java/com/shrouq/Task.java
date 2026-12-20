package com.shrouq;

import java.time.LocalDateTime;

public class Task {
    private final int id;
    private String description;
    private TaskStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(int id, String description) {
        this.id = id;
        status = TaskStatus.TODO;
        this.description = description;
        createdAt = updatedAt = LocalDateTime.now();
    }

    public Task(int id, String description, TaskStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.description = unescapeJson(description);
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setDescription(String description){
        this.description=description;
        this.updatedAt=LocalDateTime.now();
    }
   public  void setStatus(TaskStatus status){
        this.status=status;
        this.updatedAt=LocalDateTime.now();
    }
    @Override
    public String toString(){
return  id+"|"+description+"|"+status+"|"+createdAt+"|"+updatedAt;
    }
    private  String escapeJson(String value){
        value=  value.replace("\\","\\\\");
        value=value.replace("\"","\\\"");
        return value;
    }
    public  String unescapeJson(String value){
        value=  value.replace("\\\\","\\");
        value=value.replace("\\\"","\"");
        return value;
    }
    public String toJson(){
        return """
                {
                "id":%d,
                "description":"%s",
                 "status":"%s",
                 "createdAt":"%s",
                 "updatedAt":"%s"
                 }
                """.formatted(id,escapeJson(description),status,createdAt,updatedAt);
    }



}
