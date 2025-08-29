package com.hexaware.stock_aggregator.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents stock data fetched from Finnhub's free API tier.
 * Only includes fields that are reliably available without paid access.
 */
public class StockData {

    private String symbol;              // Ticker symbol
    private BigDecimal open;           // Opening price
    private BigDecimal high;           // Highest price of the day
    private BigDecimal low;            // Lowest price of the day
    private BigDecimal close;          // Closing price (same as 'last')
    private BigDecimal last;           // Last traded price
    private BigDecimal previousClose;  // Previous day's closing price
    private Long volume;               // Trading volume
    private LocalDateTime timestamp;   // Quote timestamp
    private String isin;               // ISIN code

    // Getters and Setters

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public BigDecimal getOpen() {
        return open;
    }

    public void setOpen(BigDecimal open) {
        this.open = open;
    }

    public BigDecimal getHigh() {
        return high;
    }

    public void setHigh(BigDecimal high) {
        this.high = high;
    }

    public BigDecimal getLow() {
        return low;
    }

    public void setLow(BigDecimal low) {
        this.low = low;
    }

    public BigDecimal getClose() {
        return close;
    }

    public void setClose(BigDecimal close) {
        this.close = close;
    }

    public BigDecimal getLast() {
        return last;
    }

    public void setLast(BigDecimal last) {
        this.last = last;
    }

    public BigDecimal getPreviousClose() {
        return previousClose;
    }

    public void setPreviousClose(BigDecimal previousClose) {
        this.previousClose = previousClose;
    }

    public Long getVolume() {
        return volume;
    }

    public void setVolume(Long volume) {
        this.volume = volume;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getIsin() {
        return isin;
    }

    public void setIsin(String isin) {
        this.isin = isin;
    }
}
