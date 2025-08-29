package com.hexaware.stock_aggregator.config;

import com.hexaware.stock_aggregator.model.StockData;
import com.hexaware.stock_aggregator.processor.StockDataProcessor;
import com.hexaware.stock_aggregator.reader.FinnhubStockReader;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

@Configuration
public class BatchJobConfig {

    @Bean
    Job stockDataJob(JobRepository jobRepository,
                             Step stockStep) {
        return new JobBuilder("stockDataJob", jobRepository)
            .start(stockStep)
            .build();
    }

    @Bean
    Step stockStep(JobRepository jobRepository,
                          DataSourceTransactionManager transactionManager,
                          FinnhubStockReader reader,
                          StockDataProcessor processor,
                          JdbcBatchItemWriter<StockData> writer) {
        return new StepBuilder("stockStep", jobRepository)
            .<StockData, StockData>chunk(10, transactionManager)
            .reader(reader)
            .processor(processor)
            .writer(writer)
            .build();
    }
}
