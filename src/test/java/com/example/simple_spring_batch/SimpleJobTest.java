package com.example.simple_spring_batch;

import org.junit.jupiter.api.Test;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.item.support.ListItemWriter;
import org.springframework.batch.test.JobLauncherTestUtils;
import org.springframework.batch.test.context.SpringBatchTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@SpringBatchTest
public class SimpleJobTest {
    @Autowired
    private JobLauncherTestUtils jobLauncherTestUtils;
    @Autowired
    private ListItemWriter<String> writer;

    @Test
    void job_runs_and_writes_uppercase_items() throws Exception {
        // clean previous run
        writer.getWrittenItems().clear();

        JobExecution exec = jobLauncherTestUtils.launchJob(
                new JobParametersBuilder()
                        .addString("testRun", UUID.randomUUID().toString())
                        .toJobParameters()
        );

        assertEquals(BatchStatus.COMPLETED, exec.getStatus());
        assertEquals(List.of("HELLO", "WORLD", "BATCH"), writer.getWrittenItems());
    }
}
