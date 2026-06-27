package com.github.cdeor.bitcoin_mcp_server;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class BitcoinServiceClient {

    private static final String BASE_URL = "https://api.coingecko.com/api/v3";
    private final RestClient restClient;

    public BitcoinServiceClient() {
        restClient = RestClient.create(BASE_URL);
    }

    /**
     * Returns the current Bitcoin price in the given currency (e.g. "usd", "eur", "inr").
     */
    @Tool
    public double getBitCoinPriceByCurrency(String currency) {
        Map<?, ?> response = restClient.get()
                .uri("/simple/price?ids=bitcoin&vs_currencies={currency}", currency)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(Map.class);

        if (response != null && response.containsKey("bitcoin")) {
            Map<?, ?> bitcoinData = (Map<?, ?>) response.get("bitcoin");
            Object price = bitcoinData.get(currency.toLowerCase());
            if (price instanceof Number number) {
                return number.doubleValue();
            }
        }
        throw new RuntimeException("Unable to fetch Bitcoin price for currency: " + currency);
    }

    /**
     * Returns the historical daily closing prices of Bitcoin in USD
     * for the given number of past days (e.g. 7, 30, 90).
     * Each entry in the returned list is a [timestamp, price] pair.
     */
    @Tool
    public List<List<Number>> getHistoricalBitcoinPrice(int days) {
        Map<?, ?> response = restClient.get()
                .uri("/coins/bitcoin/market_chart?vs_currency=usd&days={days}&interval=daily", days)
                .retrieve()
                .body(Map.class);

        if (response != null && response.containsKey("prices")) {
            return (List<List<Number>>) response.get("prices");
        }
        throw new RuntimeException("Unable to fetch historical Bitcoin prices for days: " + days);
    }
}
