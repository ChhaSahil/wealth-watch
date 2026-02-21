package com.tradestream.runner;

import com.tradestream.model.asset.Asset;
import com.tradestream.service.PortfolioService;
import com.tradestream.model.Portfolio;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Component
public class ConcurrencyTestRunner implements CommandLineRunner {
    private final PortfolioService portfolioService;
    public ConcurrencyTestRunner(PortfolioService portfolioService){
        this.portfolioService = portfolioService;
    }

    @Override
    public void run(String... args)throws Exception{
        System.out.println("=================================");
        System.out.println("🚀 STARTING CONCURRENCY STRESS TEST");
        System.out.println("=================================");

        int numberOfThreads = 10;
        Long userId = 101L;

        ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);
        CountDownLatch latch = new CountDownLatch(numberOfThreads);

        long startTime = System.currentTimeMillis();

        for(int i=0; i < numberOfThreads; i++){
            final int threadId = i;
            executorService.submit(()->{
                try{
                    String assetName = "Asset-Thread-" + threadId;
                    portfolioService.addAsset(userId, "EQUITY", assetName, 10, "AAPL");

                    System.out.println("✅ Thread-" + threadId + " added asset.");
                }catch (Exception e){
                    System.err.println("❌ Thread-" + threadId + " FAILED: " + e.getMessage());
                }finally{
                    latch.countDown();
                }
            });
        }
        latch.await(5, TimeUnit.SECONDS);
        long endTime = System.currentTimeMillis();

        System.out.println("=================================");
        System.out.println("🏁 TEST FINISHED in " + (endTime - startTime) + "ms");

        System.out.println("If you see 10 'Added asset' messages and NO exceptions, the LLD is Thread-Safe!");
        System.out.println("=================================");

        executorService.shutdown();
    }

}
