package com.tradestream.service;

import java.math.BigDecimal;

public interface MarketDataProvider {
    BigDecimal getPrice(String tickerSymbol);
}
