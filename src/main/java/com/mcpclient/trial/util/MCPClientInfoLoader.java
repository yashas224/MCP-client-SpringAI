package com.mcpclient.trial.util;

import io.modelcontextprotocol.client.McpSyncClient;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class MCPClientInfoLoader {

  @Autowired
  private List<McpSyncClient> mcpSyncClients;

  @PostConstruct
  public void logMcpClientInfo() {
    mcpSyncClients.forEach(
       client -> log.info("MCP Server connected: {}", client.getServerInfo().name())
    );
  }
}
