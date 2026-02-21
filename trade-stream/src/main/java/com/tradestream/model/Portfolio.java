package com.tradestream.model;

import com.tradestream.model.asset.Asset;
import com.tradestream.service.MarketDataProvider;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Data
@NoArgsConstructor
public class Portfolio {
    private Long userId;
    private List<Asset> assets = new CopyOnWriteArrayList<>();

    public Portfolio(Long userId){
        this.userId = userId;
    }

    public void addAsset(Asset asset){
        assets.add(asset);
    }

    public BigDecimal getTotalValue(MarketDataProvider marketDataProvider){
        BigDecimal total = BigDecimal.ZERO;

        for (Asset asset : assets){
            total = total.add(asset.getCurrentValue(marketDataProvider));
        }
        return total;
    }

    public double getPortfolioRiskScore(MarketDataProvider marketDataProvider){
        if(assets.isEmpty()) return 0.0;

        double totalWeightedRisk = 0.0;
        BigDecimal totalValue = getTotalValue(marketDataProvider);
        if(totalValue.compareTo(BigDecimal.ZERO)==0) return 0.0;

        for (Asset asset : assets){
            BigDecimal assetValue = asset.getCurrentValue(marketDataProvider);
            double risk = asset.getRiskValue();

            double weight = assetValue.doubleValue()/totalValue.doubleValue();
            totalWeightedRisk += (risk*weight);
        }
        return totalWeightedRisk;
    }
}
