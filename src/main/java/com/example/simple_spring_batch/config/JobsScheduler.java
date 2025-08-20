package com.example.simple_spring_batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.item.support.ListItemWriter;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class JobsScheduler {
    private final JobLauncher jobLauncher;
    private final Job uppercaseJob;
    private final Job reverseJob;

    public JobsScheduler(JobLauncher jobLauncher, Job uppercaseJob, Job reverseJob) {
        this.jobLauncher = jobLauncher;
        this.uppercaseJob = uppercaseJob;
        this.reverseJob = reverseJob;
    }

    @Scheduled(fixedRate = 60000) // every 1 minute
    public void runUppercaseJob() throws Exception {
        jobLauncher.run(
                uppercaseJob,
                new JobParametersBuilder().addLong("time", System.currentTimeMillis()).toJobParameters()
        );
        System.out.println("Scheduled uppercaseJob executed");
    }

    @Scheduled(cron = "0 */5 * * * *") // every 5 minutes
    public void runReverseJob() throws Exception {
        jobLauncher.run(
                reverseJob,
                new JobParametersBuilder().addLong("time", System.currentTimeMillis()).toJobParameters()
        );
        System.out.println("Scheduled reverseJob executed");
    }
}
