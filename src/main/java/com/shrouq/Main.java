package com.shrouq;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {
TaskRepository t=new TaskRepository();
Task task1=t.add("finish database homework");
Task task2=t.add("finish java project");
        t.updateStatus(task1.getId(),TaskStatus.DONE);
        System.out.println(t.findAll());

        System.out.println("***************************");

t.updateDesc(task1.getId(),"buy milk");
Task task3=t.add("study dsa");
        System.out.println(t.findAll());

        System.out.println("*********************");
t.delete(task2.getId());
System.out.println(t.findAll());
        System.out.println("***************************");
t.add("write the email");
        System.out.println(t.findAll());

        try {
              t.delete(99);
        }catch(TaskNotFoundException e){
            System.out.println(e.getMessage());
        }

    System.out.println(t.findByStatus(TaskStatus.DONE));


        System.out.println("*****************");
        System.out.println(t.toJson());
        try {
            t.save();
        }catch(IOException e){
            System.out.println("Error: couldn't save tasks");
        }
        String data;
        int maxId=0;
        if(Files.exists(Path.of("tasks.json"))){
            data=Files.readString(Path.of("tasks.json"));
            int start=data.indexOf("""
                    "nextId"
                    """);
            int end=data.indexOf(":",start);
            int comma=data.indexOf(",",start);
       //     int nextId=Integer.parseInt(data.substring(end,comma).trim());
            int nextId=5;
            int startId=1;
            while(startId<nextId) {
                int startid=data.indexOf("""
                        "id"
                        """);
                int startDesc=data.indexOf("""
                        "description"
                        """);
                int startStatus=data.indexOf("""
                        "status"
                        """);
                int startCreatedAt=data.indexOf("""
                        "createdAt"
                        """);
                int startUpdatedAt=data.indexOf("""
                        "updatedAt"
                        """);
 //int id=Integer.parseInt(data.substring(data.indexOf(":",startid),data.indexOf(",",startid)).trim());
                int id=1;
String desc=data.substring(data.indexOf(":",startDesc),data.indexOf(",",startDesc)).trim();
String status=data.substring(data.indexOf(":",startStatus),data.indexOf(",",startStatus)).trim();
String createdAt=data.substring(data.indexOf(":",startCreatedAt),data.indexOf(",",startCreatedAt)).trim();
String updatedAt=data.substring(data.indexOf(":",startUpdatedAt),data.indexOf(",",startUpdatedAt)).trim();
                System.out.println("""
                       %d|%s|%s|%s|%s
                        """.formatted(id,desc,status,createdAt,updatedAt));
                ++startId;

            }
        }
        }
    }

