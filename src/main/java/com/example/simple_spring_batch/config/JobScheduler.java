package com.example.simple_spring_batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.item.support.ListItemWriter;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

//@Component
public class JobScheduler {
    private final JobLauncher jobLauncher;
    private final Job simpleJob;
    private final ListItemWriter<String> writer;

    public JobScheduler(JobLauncher jobLauncher, Job simpleJob, ListItemWriter<String> writer) {
        this.jobLauncher = jobLauncher;
        this.simpleJob = simpleJob;
        this.writer = writer;
    }

    // @Scheduled(fixedRate = 30000) // every 30s (can use cron = "0 0 * * * *")
    public void runScheduledJob() throws Exception {
        writer.getWrittenItems().clear();

        JobExecution exec = jobLauncher.run(
                simpleJob,
                new JobParametersBuilder()
                        .addLong("time", System.currentTimeMillis()) // unique param
                        .toJobParameters()
        );

        System.out.println("[Scheduler] Job executed. Status: " + exec.getStatus()
                + " Items: " + writer.getWrittenItems());
    }
}
