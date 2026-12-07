package net.ilyasse.assistantservice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;
    private final SyncMcpToolCallbackProvider mcpTools;

    public ChatController(
            ChatClient.Builder builder,
            SyncMcpToolCallbackProvider mcpTools) {

        this.chatClient = builder.build();
        this.mcpTools = mcpTools;
    }

    @PostMapping
    public String chat(@RequestParam String message) {

        return chatClient.prompt()
                .system("Tu es un assistant bancaire. Réponds simplement en français.")
                .user(message)
                .toolCallbacks(mcpTools.getToolCallbacks())
                .call()
                .content();
    }
}
