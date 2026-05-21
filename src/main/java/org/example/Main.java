package org.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;


@SpringBootApplication
public class Main {
    public static void main(String[] args) {

        SpringApplication.run(Main.class, args);

    }
    @Bean
    public CommandLineRunner runPipeline(TaskRepository taskRepository){
        return args ->{

            System.out.println("===RUNNING SEED UTILITY ON STARTUP===");

            List<TaskEntity> mockData = List.of(
                    new TaskEntity("TXT-01", "ANALYZER", 45, false),
                    new TaskEntity("IMG-02","SCRAPER", 1200, true),
                    new TaskEntity("TXT-03","ANALYZER", 15, true),
                    new TaskEntity("SYS-04", "NOTIFIER", 4, false),
                    new TaskEntity("IMG-05","SCRAPER", 850, false)
            );
               // Clear out old data before every run
            taskRepository.deleteAll();
            taskRepository.saveAll(mockData);
            System.out.println(">>> Database seeded successfully with 5 operational tasks.");



        };

    }
}
