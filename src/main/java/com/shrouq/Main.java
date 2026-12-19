package com.shrouq;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class Main {
    static void main() throws IOException {
TaskRepository t=new TaskRepository();
Task task1=t.add("finish \"database\" homework");
        System.out.println(task1.toJson());
        t.save();
        String data=Files.readString(Path.of("tasks.json"));
int start=data.indexOf("description");
int end=data.indexOf(":",start)+1;
        String result=data.substring(end,data.indexOf(",",start));
        System.out.println(task1.unescapeJson(result));
//Task task2=t.add("finish java project");
//        t.updateStatus(task1.getId(),TaskStatus.DONE);
//        System.out.println(t.findAll());
//
//        System.out.println("***************************");
//
//t.updateDesc(task1.getId(),"buy milk");
//Task task3=t.add("study dsa");
//        System.out.println(t.findAll());
//
//        System.out.println("*********************");
//t.delete(task2.getId());
//System.out.println(t.findAll());
//        System.out.println("***************************");
//t.add("write the email");
//        System.out.println(t.findAll());
//
//        try {
//              t.delete(99);
//        }catch(TaskNotFoundException e){
//            System.out.println(e.getMessage());
//        }
//
//    System.out.println(t.findByStatus(TaskStatus.DONE));
//
//
//        System.out.println("*****************");
//        System.out.println(t.toJson());
//        try {
//            t.save();
//        }catch(IOException e){
//            System.out.println("Error: couldn't save tasks");
//        }
        /*
        String data;
        int maxId=0;
        if(Files.exists(Path.of("tasks.json"))){
            data=Files.readString(Path.of("tasks.json"));
            int start=data.indexOf("\"nextId\"");
            int end=data.indexOf(":",start)+1;
            int comma=data.indexOf(",",start);
        int nextId=Integer.parseInt(data.substring(end,comma).trim());
            int startId=1;
            int pos=0;
            while(true) {
                int startid=data.indexOf("\"id\"",pos);
                if(startid==-1)break;
                int startDesc=data.indexOf("\"description\"",startid);
                int startStatus=data.indexOf("\"status\"",startid);
                int startCreatedAt=data.indexOf("\"createdAt\"",startid);
                int startUpdatedAt=data.indexOf("\"updatedAt\"",startid);
 int id=Integer.parseInt(data.substring(data.indexOf(":",startid)+1,data.indexOf(",",startid)).trim());
String desc=data.substring(data.indexOf(":",startDesc)+2,data.indexOf(",",startDesc)-1).trim();
String status=data.substring(data.indexOf(":",startStatus)+2,data.indexOf(",",startStatus)-1).trim();
String createdAt=data.substring(data.indexOf(":",startCreatedAt)+2,data.indexOf(",",startCreatedAt)-1).trim();
int close=data.indexOf("}",startUpdatedAt);
String updatedAt=data.substring(data.indexOf(":",startUpdatedAt)+2,close-1).trim();
                System.out.println("""
                       %d|%s|%s|%s|%s
                        """.formatted(id,desc,status,createdAt,updatedAt));
                pos=startid+1;

            }
        }*/


        }
    }

