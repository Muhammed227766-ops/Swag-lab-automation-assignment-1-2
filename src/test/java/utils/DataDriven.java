package utils;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;

public class DataDriven {

    // Read test data from JSON file
    public static JSONObject jsonReader()
            throws IOException, ParseException {

        JSONParser parser = new JSONParser();

        try (FileReader reader =
                     new FileReader("src/test/resources/testData.json")) {

            JSONObject data = (JSONObject) parser.parse(reader);

            return data;
        }
    }
}