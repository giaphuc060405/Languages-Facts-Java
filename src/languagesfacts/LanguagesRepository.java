import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class LanguagesRepository {
    public List<Languages> getLanguages() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File("src/resources/Facts.json"));
        JsonNode languagesNode = root.path("languages");

         return mapper.convertValue(
                languagesNode,
                new TypeReference<>() {
                }
        );
    }

}
