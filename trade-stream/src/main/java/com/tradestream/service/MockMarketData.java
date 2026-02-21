package com.tradestream.service;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class MockMarketData implements MarketDataProvider {
    @Override
    public BigDecimal getPrice(String tickerSymbol){
        double randomPrice = ThreadLocalRandom.current().nextDouble(100.0,150.0);
        return BigDecimal.valueOf(randomPrice);
    }
}
