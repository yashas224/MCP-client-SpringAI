package com.mcpclient.trial.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MCPClientController {

  private final ChatClient chatClient;

  public MCPClientController(ChatClient.Builder chatClientBuilder, SyncMcpToolCallbackProvider toolCallbackProvider) {
    this.chatClient = chatClientBuilder.defaultToolCallbacks(toolCallbackProvider.getToolCallbacks())
       .defaultAdvisors(new SimpleLoggerAdvisor()).build();
  }

  @GetMapping(value = "/chat",produces = MediaType.TEXT_PLAIN_VALUE)
  public ResponseEntity<String> chat(@RequestParam(name = "message") String message,
                                     @RequestParam(value = "userName", required = false) String userName) {

    String userMessage = StringUtils.hasText(userName)
       ? "User with username: %s and Message: %s".formatted(userName, message) : message;

    String response = chatClient.prompt().user(userMessage).call().content();
    return ResponseEntity.ok(response);
  }
}
