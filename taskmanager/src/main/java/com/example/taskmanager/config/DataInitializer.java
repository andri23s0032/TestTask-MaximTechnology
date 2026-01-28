package com.example.taskmanager.config;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(TaskRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Task task1 = new Task();
                task1.setTitle("Купить продукты");
                task1.setDescription("Молоко, хлеб, яйца");
                task1.setDueDate(LocalDateTime.now().plusHours(2));
                task1.setCompleted(false);
                
                Task task2 = new Task();
                task2.setTitle("Подготовить отчет");
                task2.setDescription("Ежеквартальный отчет для руководства");
                task2.setDueDate(LocalDateTime.now().plusHours(4));
                task2.setCompleted(true);
                task2.setCompletedAt(LocalDateTime.now().minusHours(1));
                
                Task task3 = new Task();
                task3.setTitle("Встреча с командой");
                task3.setDescription("Обсуждение нового проекта");
                task3.setDueDate(LocalDateTime.now().plusDays(2).withHour(11).withMinute(0));
                task3.setCompleted(false);
                
                Task task4 = new Task();
                task4.setTitle("Оплатить счета");
                task4.setDescription("Коммунальные услуги и интернет");
                task4.setDueDate(LocalDateTime.now().plusDays(5).withHour(23).withMinute(59));
                task4.setCompleted(false);
                
                Task task5 = new Task();
                task5.setTitle("Тренировка");
                task5.setDescription("Спортзал в 19:00");
                task5.setDueDate(LocalDateTime.now().plusDays(15).withHour(19).withMinute(0));
                task5.setCompleted(false);
                
                repository.save(task1);
                repository.save(task2);
                repository.save(task3);
                repository.save(task4);
                repository.save(task5);
                
                System.out.println("Test data initialized successfully!");
            }
        };
    }
}