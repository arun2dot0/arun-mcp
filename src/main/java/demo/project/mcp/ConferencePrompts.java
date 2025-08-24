package demo.project.mcp;

import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConferencePrompts {

    private static final Logger log = LoggerFactory.getLogger(ConferencePrompts.class);

    public List<McpServerFeatures.SyncPromptSpecification> listPrompts() {
        return List.of(sessionsPerDayPrompt());
    }

    private McpServerFeatures.SyncPromptSpecification sessionsPerDayPrompt() {
        // Define the prompt with no arguments
        var prompt = new McpSchema.Prompt(
                "arun-info",
                "Analyze the information provided for Arun Selvamani",
                List.of() // No arguments needed
        );

        // Create the handler
        return new McpServerFeatures.SyncPromptSpecification(
                prompt,
                (exchange, request) -> {
                    var message = new McpSchema.PromptMessage(
                            McpSchema.Role.USER,
                            new McpSchema.TextContent("As some one interested in knowing more information about Arun Selvamani:\n\n" +
                                    "1. What is Arun's latest Project?\n" +
                                    "2. What are his biggest achievements?\n" +
                                    "3. What are Arun's main skills.\n\n" +
                                    "Use arun-info-tool to get the information. This tool returns a json with all relevant information.")
                    );
                    return new McpSchema.GetPromptResult(
                            "Arun Selvamani Professional INformation",
                            List.of(message)
                    );
                }
        );
    }

}
