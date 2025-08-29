package com.hexaware.stock_aggregator.writer;

import com.hexaware.stock_aggregator.model.StockData;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class StockDataWriter {

    @Bean
    JdbcBatchItemWriter<StockData> writer(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<StockData>()
            .itemSqlParameterSourceProvider(new org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider<>())
            .sql("INSERT INTO stock_data (symbol, open, high, low, close, last, volume, timestamp) " +
                 "VALUES (:symbol, :open, :high, :low, :close, :last, :volume, :timestamp)")
            .dataSource(dataSource)
            .build();
    }
}
