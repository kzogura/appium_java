package com.example.base;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.InputStream;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.Map;

public class BaseTest {

    protected IOSDriver driver;

    private static final String APPIUM_SERVER_URL = System.getProperty(
            "appium.url", "http://127.0.0.1:4723");

    @BeforeEach
    public void setUp() throws Exception {
        XCUITestOptions options = loadCapabilities();
        driver = new IOSDriver(new URL(APPIUM_SERVER_URL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private XCUITestOptions loadCapabilities() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream stream = getClass().getClassLoader()
                .getResourceAsStream("capabilities.json");
        if (stream == null) {
            throw new IllegalStateException(
                    "capabilities.json not found on classpath");
        }
        JsonNode root = mapper.readTree(stream);
        XCUITestOptions options = new XCUITestOptions();
        Iterator<Map.Entry<String, JsonNode>> fields = root.fields();
        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> entry = fields.next();
            String key = entry.getKey();
            JsonNode valueNode = entry.getValue();
            Object value = jsonNodeToObject(valueNode);
            options.setCapability(key, value);
        }
        return options;
    }

    private Object jsonNodeToObject(JsonNode node) {
        if (node.isBoolean()) {
            return node.booleanValue();
        } else if (node.isIntegralNumber()) {
            long val = node.longValue();
            if (val >= Integer.MIN_VALUE && val <= Integer.MAX_VALUE) {
                return (int) val;
            }
            return val;
        } else if (node.isDouble() || node.isFloat()) {
            return node.doubleValue();
        } else {
            return node.asText();
        }
    }
}
