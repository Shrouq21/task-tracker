package com.shrouq;

public class TaskNotFoundException extends RuntimeException {

   public  TaskNotFoundException(int id){
       super("Error: Task "+id+" not found");
   }
}
