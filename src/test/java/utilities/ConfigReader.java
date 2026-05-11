package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    Properties properties;
    public ConfigReader() throws IOException {
        FileInputStream file=new FileInputStream("src/test/resources/config.properties");
        properties.load(file);
    }
    public String getBrowser(){
        return properties.getProperty("browser");
    }
    public String getBaseUrl(){
        return properties.getProperty("baseurl");
    }
    public int getTimeout(){
        return Integer.parseInt(properties.getProperty("timeout"));
    }
}
