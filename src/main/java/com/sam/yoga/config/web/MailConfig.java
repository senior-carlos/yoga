package com.sam.yoga.config.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class MailConfig {

    @Bean(name = "tasksExecutor")
    public TaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2); // Количество основных потоков
        executor.setMaxPoolSize(3);  // Максимальное количество потоков
        executor.setQueueCapacity(100); // Размер очереди задач
        executor.setThreadNamePrefix("EmailSender-");
        executor.initialize();
        return executor;
    }

//    @Bean(name="tasksExecutorScheduler")
//    public ThreadPoolTaskScheduler taskScheduler() {
//        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
//        scheduler.setPoolSize(3); // Установите размер пула согласно вашим требованиям
//        scheduler.setThreadNamePrefix("TaskScheduler-");
//        scheduler.initialize();
//        return scheduler;
//    }

}
