package com.github.cdeor.bitcoin_mcp_server;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class BitcoinServiceClient {

    private static final String BASE_URL = "";
    private final RestClient restClient;

    public BitcoinServiceClient(RestClient.Builder builder) {
        restClient = builder.baseUrl(BASE_URL).build();
    }

    public double getBitCoinPrice() {
        return 0.0;
    }
}
