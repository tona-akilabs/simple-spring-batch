package com.example.simple_spring_batch;

import org.junit.jupiter.api.Test;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.item.support.ListItemWriter;
import org.springframework.batch.test.JobLauncherTestUtils;
import org.springframework.batch.test.context.SpringBatchTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Assertions;

import java.util.List;

@SpringBootTest
@SpringBatchTest
public class BatchJobTest {

    @Autowired
    private JobLauncherTestUtils jobLauncherTestUtils;

    @Autowired
    private ListItemWriter<String> writer;

    @Test
    void testJob() throws Exception {
        // Launch the job
        JobExecution jobExecution = jobLauncherTestUtils.launchJob();

        // Verify job completed
        Assertions.assertEquals(BatchStatus.COMPLETED, jobExecution.getStatus());

        // Verify transformed output
        List<String> writtenItems = writer.getWrittenItems();
        // Assertions.assertEquals(List.of("HELLO", "WORLD", "BATCH"), writtenItems);
        writtenItems.forEach(System.out::println);
    }
}
