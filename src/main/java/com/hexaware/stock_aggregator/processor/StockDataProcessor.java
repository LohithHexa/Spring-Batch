package com.hexaware.stock_aggregator.processor;

import com.hexaware.stock_aggregator.model.StockData;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class StockDataProcessor implements ItemProcessor<StockData, StockData> {

    @Override
    public StockData process(StockData item) {
        // Normalize or enrich if needed
        if (item.getLast() == null && item.getClose() != null) {
            item.setLast(item.getClose()); // Ensure last is always set
        }

        // Additional logic can be added here later (e.g., filtering, tagging)
        return item;
    }
}
