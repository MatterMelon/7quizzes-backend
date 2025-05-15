package it.sevenbits.sevenquizzes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

/**
 * Config for task scheduler
 */
@Configuration
public class SchedulerConfig {
    private final int poolSize = 5;

    /**
     * TaskScheduler bean
     * @return TaskScheduler
     */
    @Bean
    public TaskScheduler taskScheduler() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(poolSize);
        scheduler.setThreadNamePrefix("game-scheduler-");
        return scheduler;
    }
}
