package demo.project.mcp;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

@Component
public class PersonTools {

    private static final Logger log = LoggerFactory.getLogger(PersonTools.class);
    private final ObjectMapper objectMapper;

    public PersonTools(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    Person person;

    @Tool(name = "person-info", description = "Returns all information about Person")
    public Person findPerson() {
        return person;
    }

    // Additional Tools

    @PostConstruct
    public void init() {
        log.info("Loading Sessions from JSON file 'person.json'");
        try (InputStream inputStream = TypeReference.class.getResourceAsStream("/data/persons.json")) {
            this.person = objectMapper.readValue(inputStream, Person.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON data", e);
        }
    }

}
