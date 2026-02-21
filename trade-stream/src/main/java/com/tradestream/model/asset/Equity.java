package com.tradestream.model.asset;

import com.tradestream.service.MarketDataProvider;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
public class Equity extends Asset {
    private String tickerSymbol;
    private double quantity;

    @Override
    public BigDecimal getCurrentValue(MarketDataProvider provider){
        BigDecimal currentPrice = provider.getPrice(this.tickerSymbol);
        return currentPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public double getRiskValue(){
        return 8.5;
    }
}
