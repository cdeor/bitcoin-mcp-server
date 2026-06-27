package com.github.cdeor.bitcoin_mcp_server;


import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.ServerParameters;
import io.modelcontextprotocol.client.transport.StdioClientTransport;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.json.jackson3.JacksonMcpJsonMapper;
import io.modelcontextprotocol.spec.McpSchema;
import tools.jackson.core.json.JsonReadFeature;
import tools.jackson.core.json.JsonWriteFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.Map;

public class ClientStdio {
    public static void main(String[] args) {

        ServerParameters params = ServerParameters.builder("java")
                .args("-jar",
                        "target/bitcoin-mcp-server-0.0.1-SNAPSHOT.jar")
                .build();

        JsonMapper jsonMapper = JsonMapper.builder().build();

        JacksonMcpJsonMapper mapper = new JacksonMcpJsonMapper(jsonMapper);
        StdioClientTransport transport = new StdioClientTransport(params, mapper);

        McpSyncClient client = McpClient.sync(transport).build();
        client.initialize();

        McpSchema.ListToolsResult listTools = client.listTools();

        System.out.println("Available tools : " + listTools);

        String currency = "USD";

        McpSchema.CallToolRequest callToolRequest =
                new McpSchema.CallToolRequest(
                        "getBitCoinPriceByCurrency",
                        Map.of("currency", currency));

        McpSchema.CallToolResult callToolResult = client.callTool(callToolRequest);

        System.out.println("Bitcoin price in " + currency + ":" + callToolResult);

        client.closeGracefully();
    }
}
