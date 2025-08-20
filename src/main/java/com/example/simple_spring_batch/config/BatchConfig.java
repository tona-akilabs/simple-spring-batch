package com.example.simple_spring_batch.config;

import com.example.simple_spring_batch.model.User;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.support.ListItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

//@Configuration
//@EnableBatchProcessing
public class BatchConfig {

    @Bean
    public FlatFileItemReader<User> reader() {
        return new FlatFileItemReaderBuilder<User>()
                .name("userReader")
                .resource(new ClassPathResource("user_list.csv"))
                .delimited()
                .names("username", "emailAddress", "teamName", "country", "accountType", "referralCode", "createdAt", "updatedAt") // Username,Email address,Team name,Country,Account Type,Referral code,Created at,Updated at
                .targetType(User.class)
                .build();
    }

    @Bean
    public ItemProcessor<User, String> processor() {
        return user -> user.getEmailAddress().toUpperCase();
    }

    @Bean
    public ListItemWriter<String> writer() {
        return new ListItemWriter<>();
    }

    @Bean
    public Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager) {

        return new StepBuilder("simpleStep", jobRepository)
                .<User, String>chunk(2, transactionManager)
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
    }
}
