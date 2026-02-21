package com.tradestream.model.asset;

import com.tradestream.service.MarketDataProvider;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class FixedDeposit extends Asset {

    private double interestRate;
    private LocalDateTime maturityDate;

    @Override
    public BigDecimal getCurrentValue(MarketDataProvider provider) {
        long daysElapsed = Duration.between(getPurchaseDate(), LocalDateTime.now()).toDays();
        double yearFraction = daysElapsed/365.0;

        BigDecimal interest = getInvestedAmount().
                multiply(BigDecimal.valueOf(interestRate/100))
                .multiply(BigDecimal.valueOf(yearFraction));
        return getInvestedAmount().add(interest);
    }

    @Override
    public double getRiskValue() {
        return 0.5;
    }
}
