package com.example.base;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import io.github.cdimascio.dotenv.Dotenv;
import java.io.InputStream;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.Map;

public class BaseTest {

    protected IOSDriver driver;

    @BeforeEach
    public void setUp() throws Exception {
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        String appiumServerUrl = dotenv.get("APPIUM_SERVER_URL",
                System.getenv("APPIUM_SERVER_URL") != null
                        ? System.getenv("APPIUM_SERVER_URL")
                        : "http://127.0.0.1:4723");
        XCUITestOptions options = loadCapabilities(dotenv);
        driver = new IOSDriver(new URL(appiumServerUrl), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private XCUITestOptions loadCapabilities(Dotenv dotenv) throws Exception {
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

        // 機密情報・環境依存の値は .env または環境変数から上書きする（capabilities.json には記載しない）
        String bundleId = dotenv.get("BUNDLE_ID", System.getenv("BUNDLE_ID"));
        if (bundleId != null && !bundleId.isEmpty()) {
            options.setCapability("appium:bundleId", bundleId);
        }
        String xcodeOrgId = dotenv.get("XCODE_ORG_ID", System.getenv("XCODE_ORG_ID"));
        if (xcodeOrgId != null && !xcodeOrgId.isEmpty()) {
            options.setCapability("appium:xcodeOrgId", xcodeOrgId);
        }
        String xcodeSigningId = dotenv.get("XCODE_SIGNING_ID", System.getenv("XCODE_SIGNING_ID"));
        if (xcodeSigningId != null && !xcodeSigningId.isEmpty()) {
            options.setCapability("appium:xcodeSigningId", xcodeSigningId);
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
