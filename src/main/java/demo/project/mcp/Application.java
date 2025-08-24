package demo.project.mcp;

import io.modelcontextprotocol.server.McpServerFeatures;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	public List<ToolCallback> arunSessionTools(PersonTools sessionTools) {
		return List.of(ToolCallbacks.from(sessionTools));
	}

	@Bean
	public List<McpServerFeatures.SyncPromptSpecification> arunPrompts(ConferencePrompts prompts) {
		return prompts.listPrompts();
	}

	@Bean
	public List<McpServerFeatures.SyncResourceSpecification> arunResources(PersonResource speakersResource) {
		return speakersResource.listResources();
	}

}
