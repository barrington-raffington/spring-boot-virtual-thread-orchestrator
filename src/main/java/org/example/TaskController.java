package org.example;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController // Tells spring boot that this class handles web API requests
@RequestMapping("/api/tasks") // Set the base url path to http://localhost:8080/api/tasks

public class TaskController {

    private final ExecutorService taskExecutor;
    private final TaskRepository taskRepository;
    //Spring automatically injects our database repository via constructor dependency injection
    public TaskController(TaskRepository taskRepository, ExecutorService taskExecutor){
        this.taskRepository = taskRepository;
        this.taskExecutor = taskExecutor;

    }

    @PostMapping("/process") // Maps HTTP POST requests to http://localhost:8080/api/tasks/process
    public String triggerOrchestrator(@Valid @RequestBody TaskEntity taskEntity){

        taskExecutor.submit(() -> {

            try {
                System.out.println("Execution Engine active on: " + Thread.currentThread());
                taskRepository.save(taskEntity);
                Thread.sleep(5000);
                taskRepository.save(taskEntity);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
            return "Task accepted and processing concurrently in the background.";
        }
    @PostMapping("/submit")//Maps HTTP POST request to http://localhost.8080/api/tasks/submit
    public String submitDynamicTask(@org.springframework.web.bind.annotation.RequestBody TaskEntity inboundTask){
        System.out.println(">>> Intercepted Incoming Network JSON Payload for Task ID: " + inboundTask.getTaskId());

        //1. Persist the brand-new task permanently to PostgreSQL on the fly
        TaskEntity savedTask = taskRepository.save(inboundTask);
        System.out.println(">>> Dynamic asset safely registered in PostgreSQL database. ");

        //2. Fire and forget the heavy processing off to a dedicated Virtual Thread
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()){
            executor.submit(()-> simulateHeavyAgentTask(savedTask.getTaskId()));
        }

        return "Task [" + savedTask.getTaskId() + "] successful processed and verified!";
    }
    private void simulateHeavyAgentTask(String taskId){
        System.out.println("[" + Thread.currentThread().getName() + "] -> REST Agent executing task: " + taskId);
        try {
            Thread.sleep(2000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        System.out.println("[" + Thread.currentThread().getName() + "] -> REST Agent finished task" + taskId);
    }

    public ExecutorService getTaskExecutor() {
        return taskExecutor;
    }
}
