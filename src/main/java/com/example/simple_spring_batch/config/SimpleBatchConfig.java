package com.example.simple_spring_batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.batch.item.support.ListItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.List;

@Configuration
//@EnableBatchProcessing
public class SimpleBatchConfig {
    /*@Bean
    public ItemReader<String> reader() {
        return new ListItemReader<>(List.of("hello", "world", "batch"));
    }*/

    /*@Bean
    public ItemProcessor<String, String> processor() {
        return item -> item.toUpperCase();
    }*/

    @Bean
    public ListItemWriter<String> writer() {
        return new ListItemWriter<>();
    }

    @Bean
    public ListItemWriter<String> reverseWriter() {
        return new ListItemWriter<>();
    }

    /*@Bean
    public Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager) {

        return new StepBuilder("simpleStep", jobRepository)
                .<String, String>chunk(2, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }

    @Bean
    public Job job(JobRepository jobRepository, Step step) {
        return new JobBuilder("simpleJob", jobRepository)
                .start(step)
                .build();
    }*/

    // ===== Job 1: Uppercase =====
    @Bean
    public Job uppercaseJob(JobRepository jobRepository, PlatformTransactionManager txManager) {
        var reader = new ListItemReader<>(List.of("hello", "world", "batch"));
        var processor = (ItemProcessor<String, String>) String::toUpperCase;
        var step = new StepBuilder("uppercaseStep", jobRepository)
                .<String, String>chunk(2, txManager)
                .reader(reader)
                .processor(processor)
                .writer(writer())
                .build();

        return new JobBuilder("uppercaseJob", jobRepository)
                .start(step)
                .build();
    }

    // ===== Job 2: Reverse =====
    @Bean
    public Job reverseJob(JobRepository jobRepository, PlatformTransactionManager txManager) {
        var reader = new ListItemReader<>(List.of("abc", "def"));
        var processor = (ItemProcessor<String, String>) s -> new StringBuilder(s).reverse().toString();
        var step = new StepBuilder("reverseStep", jobRepository)
                .<String, String>chunk(2, txManager)
                .reader(reader)
                .processor(processor)
                .writer(reverseWriter())
                .build();

        return new JobBuilder("reverseJob", jobRepository)
                .start(step)
                .build();
    }
}
