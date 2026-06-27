package com.github.cdeor.bitcoin_mcp_server;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BitcoinMcpServerApplication {

    @Autowired
    BitcoinServiceClient client;

	public static void main(String[] args) {
		SpringApplication.run(BitcoinMcpServerApplication.class, args);

	}

}
