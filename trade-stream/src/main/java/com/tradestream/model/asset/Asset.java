package com.tradestream.model.asset;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.tradestream.service.MarketDataProvider;

@Data
public abstract class Asset {
    private String id;
    private Long userId;
    private String name;
    private BigDecimal investedAmount;
    private LocalDateTime purchaseDate;

    public abstract BigDecimal getCurrentValue(MarketDataProvider provider);
    public abstract double getRiskValue();

}

