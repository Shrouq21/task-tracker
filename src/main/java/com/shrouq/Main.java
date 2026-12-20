package com.shrouq;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() throws IOException {
TaskRepository t=new TaskRepository();
t.load();
List<Task>t1=t.findAll();
for(Task x1:t1){
    System.out.println(x1);
}
//
//
//while(true){
//    Scanner s=new Scanner(System.in);
//    System.out.println("Enter your task description\n");
//    String desc=s.nextLine();
//    t.add(desc);
//    t.save();
//
//    List<Task> tasks=t.findAll();
//    for(Task x:tasks){
//        System.out.println(x);
//    }
//    System.out.println("\n");
}


        }


