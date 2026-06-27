package com.github.cdeor.bitcoin_mcp_server;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

@SpringBootTest
class BitcoinMcpServerApplicationTests {

    @Autowired
    BitcoinServiceClient client;

    @Test
    void bitCoinPrice() {
        String currency = "USD";
        double usd = client.getBitCoinPriceByCurrency(currency);
        System.out.println(usd);
    }

    @Test
    void bitCoinHistoricalPrice() {
        int days = 10;
        List<List<Number>> history = client.getHistoricalBitcoinPrice(days);
        for (List<Number> data : history) {

            Long epochMilli = (Long) data.get(0);
            Double price = (Double) data.get(1);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            Instant instant = Instant.ofEpochMilli(epochMilli);
            LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.of("Asia/Calcutta"));

            String formattedDate = formatter.format(dateTime);
            System.out.print(formattedDate + " ");
            System.out.print(price);
            System.out.println();
        }

    }

}
