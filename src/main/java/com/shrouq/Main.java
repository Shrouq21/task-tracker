package com.shrouq;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[]args) throws IOException {
        TaskRepository t =new TaskRepository();
        if(args.length==0) {System.out.println("There is no input");return;}
        switch(args[0]){
            case "add":
                if(args.length==1){
                    System.out.println("Empty Description");
                    return;
                }
                t.add(args[1]);
                break;
            case "update":
                if(args.length==1){
                    System.out.println("Empty Description");
                    return;
                }
                try {
                    t.updateDesc(Integer.parseInt(args[1]), args[2]);
                }catch(TaskNotFoundException e){
                    System.out.println("Task Not Found");
                }
                break;
            case "mark-in-progress":
                if(args.length==1){
                    System.out.println("Invalid id");
                    return;
                }
                try {
                    t.updateStatus(Integer.parseInt(args[1]), TaskStatus.IN_PROGRESS);
                }catch(TaskNotFoundException e) {System.out.println("Task Not Found");}
               break;
            case "mark-done":
                if(args.length==1){
                    System.out.println("Invalid id");
                    return;
                }
                try {
                    t.updateStatus(Integer.parseInt(args[1]),TaskStatus.DONE);
                }catch(TaskNotFoundException e) {System.out.println("Task Not Found");}
                break;
            case "mark-todo":
                if(args.length==1){
                    System.out.println("Invalid id");
                    return;
                }
                try {
                    t.updateStatus(Integer.parseInt(args[1]),TaskStatus.TODO);
                }catch(TaskNotFoundException e)
                {System.out.println("Task Not Found");}
                break;
            case "list":
                List<Task>task;
                if(args.length>1){
                    String s=args[1].toUpperCase().replace('-','_');
                    if(!(s.equals("DONE") || s.equals("IN_PROGRESS")||s.equals("TODO")))
                    {
                        System.out.println("Invalid input");
                        return;
                    }
                   task = t.findByStatus(TaskStatus.valueOf(s));
                }
                else {
                    task = t.findAll();
                }
                for (Task x : task) System.out.println(x);
                break;
            case "delete":
                try {
                    int id = Integer.parseInt(args[1]);
                    t.delete(id);
                }catch(NumberFormatException e){
                    System.out.println("Invalid input");
                }
                break;
            default:
                System.out.println("Invalid input");
        }
}


        }


