package demo.project.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class PersonResource {

    private static final Logger log = LoggerFactory.getLogger(PersonResource.class);
    private final ObjectMapper objectMapper;

    public PersonResource(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public List<McpServerFeatures.SyncResourceSpecification> listResources() {
        // Define the Dan Vega speaker resource
        var arunResource = new McpSchema.Resource(
                "person://arun-selvamani",
                "Professional and Public Information about Arun Selvamani",
                "application/json",
                "person://arun-selvamani",
                null
        );

        // Create the handler
        return List.of(
            new McpServerFeatures.SyncResourceSpecification(
                arunResource,
                (exchange, request) -> new McpSchema.ReadResourceResult(
                    List.of(new McpSchema.TextResourceContents(
                        "person://arun-selvamani",
                        "application/json",
                        getArunData()
                    ))
                )
            )
        );
    }

    private String getArunData() {
        try {
            Map<String, Object> arunInfo = Map.of(
                    "name", "Arun Selvamani",
                    "title", "Principal Engineer",
                    "bio", "Principal Engineer and Expertise in Building Security Tools. Expert in Container Security and Kubernetes . Java and Spring Enthusiast and AI Engineer with Experience in Machine Learning and LLM",
                    "expertise", List.of(
                            "Java Development",
                            "Spring Boot & Spring Framework",
                            "API abd Web Development",
                            "Microservices and Orchestration",
                            "Spring AI & AI Integration",
                            "Model Context Protocol (MCP)",
                            "Python"
                    ),
                    "experience", Map.of(
                            "currentRole", "Principal Engineer",
                            "yearsExperience", "20+",
                            "background", "Full-stack developer now focussed on Security tooling and AI"
                    ),
                    "content", Map.of(
                            "ai-blog", "https://2minai.blogspot.com",
                            "security-blog", "https://2minsecurity.blogspot.com",
                            "github", "https://github.com/arun2dot0"
                    ),
                    "personalNote", "Known for developing resilient high volume architectures for different usecases."
            );

            return objectMapper.writeValueAsString(arunInfo);
        } catch (Exception e) {
            log.error("Error generating Dan Vega speaker data", e);
            return "{}";
        }
    }
}