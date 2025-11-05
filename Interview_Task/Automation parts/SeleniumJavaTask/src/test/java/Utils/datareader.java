package Utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
public class datareader {
     private static JsonNode rootNode;

        static {
            try {
                ObjectMapper mapper = new ObjectMapper();
                rootNode = mapper.readTree(new File("src/test/resources/data/data.json"));
            } catch (IOException e) {
                throw new RuntimeException("Failed to load testData.json", e);
            }
        }

        public static String getLoginMobile() {
            return rootNode.get("login").get("mobile").asText();
        }

        public static String getLoginPassword() {
            return rootNode.get("login").get("password").asText();
        }

        public static String getSearchTerm() {
            return rootNode.get("search").get("term").asText();
        }

        public static JsonNode getItems() {
            return rootNode.get("items");
        }
    }

