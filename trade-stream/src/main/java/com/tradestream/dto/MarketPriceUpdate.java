package com.tradestream.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MarketPriceUpdate {
    private String tickerSymbol;
    private BigDecimal price;
    private LocalDateTime timestamp;
}
