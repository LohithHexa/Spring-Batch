package com.hexaware.stock_aggregator.reader;

import com.hexaware.stock_aggregator.model.StockData;
import org.springframework.batch.item.ItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

@Component
public class FinnhubStockReader implements ItemReader<StockData> {

    @Value("${finnhub.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private Iterator<String> symbolIterator;

    @Override
    public StockData read() {
        if (symbolIterator == null) {
            List<String> symbols = fetchSymbols("US"); 
            symbolIterator = symbols.iterator();
        }

        if (!symbolIterator.hasNext()) {
            return null; 
        }

        String symbol = symbolIterator.next();
        StockData stockData = new StockData();
        stockData.setSymbol(symbol);


        String quoteUrl = String.format("https://finnhub.io/api/v1/quote?symbol=%s&token=%s", symbol, apiKey);
        QuoteResponse quote = restTemplate.getForObject(quoteUrl, QuoteResponse.class);

        if (quote != null) {
            stockData.setOpen(toBigDecimal(quote.getO()));
            stockData.setHigh(toBigDecimal(quote.getH()));
            stockData.setLow(toBigDecimal(quote.getL()));
            stockData.setClose(toBigDecimal(quote.getC()));
            stockData.setLast(toBigDecimal(quote.getC())); 
            stockData.setPreviousClose(toBigDecimal(quote.getPc()));
            stockData.setTimestamp(toLocalDateTime(quote.getT()));
        }

        // Fetch profile data
        String profileUrl = String.format("https://finnhub.io/api/v1/stock/profile2?symbol=%s&token=%s", symbol, apiKey);
        ProfileResponse profile = restTemplate.getForObject(profileUrl, ProfileResponse.class);

        if (profile != null) {
            stockData.setIsin(profile.getIsin());
        }

        return stockData;
    }

    private List<String> fetchSymbols(String exchange) {
        String url = String.format("https://finnhub.io/api/v1/stock/symbol?exchange=%s&token=%s", exchange, apiKey);
        SymbolResponse[] response = restTemplate.getForObject(url, SymbolResponse[].class);
        if (response == null) return List.of();

        return Arrays.stream(response)
                     .map(SymbolResponse::getSymbol)
                     .filter(s -> s != null && !s.isBlank())
                     .distinct()
                     .limit(50) 
                     .collect(Collectors.toList());
    }

    private BigDecimal toBigDecimal(Double value) {
        return value != null ? BigDecimal.valueOf(value) : null;
    }

    private LocalDateTime toLocalDateTime(Long epochSeconds) {
        return epochSeconds != null ? LocalDateTime.ofInstant(Instant.ofEpochSecond(epochSeconds), ZoneId.systemDefault()) : null;
    }



    private static class QuoteResponse {
        private Double c; // current price
        private Double o; // open
        private Double h; // high
        private Double l; // low
        private Double pc; 
        private Long t; 

        public Double getC() { return c; }
        public Double getO() { return o; }
        public Double getH() { return h; }
        public Double getL() { return l; }
        public Double getPc() { return pc; }
        public Long getT() { return t; }
    }

    private static class ProfileResponse {
        private String isin;

        public String getIsin() { return isin; }
    }

    private static class SymbolResponse {
        private String symbol;

        public String getSymbol() { return symbol; }
    }
}
