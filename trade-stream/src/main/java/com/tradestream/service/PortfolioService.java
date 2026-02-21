package com.tradestream.service;

import com.tradestream.factory.AssetFactory;
import org.springframework.stereotype.Service;
import com.tradestream.model.asset.Asset;
import com.tradestream.model.Portfolio;

import javax.sound.sampled.Port;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PortfolioService {
    private final MarketDataProvider marketDataProvider;
    private final Map<Long,Portfolio> portfolioCache = new ConcurrentHashMap<>();

    public PortfolioService(MarketDataProvider marketDataProvider){
        this.marketDataProvider = marketDataProvider;
    }

    public Portfolio createPortfolio(Long userId){
        return portfolioCache.computeIfAbsent(userId, k-> new Portfolio(userId));
    }

    public void addAsset(Long userId, String type, String name, double valueOrQty, String sybmbolOrRate){
        Portfolio portfolio = createPortfolio(userId);
        Asset asset = AssetFactory.createAsset(type);
        asset.setName(name);

        if (asset instanceof com.tradestream.model.asset.Equity){
            ((com.tradestream.model.asset.Equity) asset).setTickerSymbol(sybmbolOrRate);
            ((com.tradestream.model.asset.Equity) asset).setQuantity(valueOrQty);
        } else if (asset instanceof com.tradestream.model.asset.FixedDeposit) {
            
        }

        portfolio.addAsset(asset);
        System.out.println("Asset added for user " + userId + ": " + name);
    }

    public BigDecimal getPortfolioValue(Long userId){
        Portfolio portfolio = portfolioCache.get(userId);
        if(portfolio==null) return BigDecimal.ZERO;

        return portfolio.getTotalValue(marketDataProvider);
    }

    public double getPortfolioRisk(Long userId){
        Portfolio portfolio = portfolioCache.get(userId);
        if(portfolio==null) return 0.0;

        return portfolio.getPortfolioRiskScore(marketDataProvider);
    }

}
