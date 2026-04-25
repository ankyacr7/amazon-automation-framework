package com.amazon.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties properties;

    public ConfigReader() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("./src/test/resources/configurations/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getUrl() {
        return properties.getProperty("URL");
    }

    public String getQAUrl() {
        return properties.getProperty("QAURL");
    }

    public String getDevUrl() {
        return properties.getProperty("DEVURL");
    }

    public String getBrowser() {
        return properties.getProperty("BROWSER");
    }

    public String getValidEmail() {
        return properties.getProperty("VALIDEMAIL");
    }

    public String getValidPassword() {
        return properties.getProperty("VALIDPWD");
    }

    public String getMysqlUser() {
        return properties.getProperty("MYSQLUSERID");
    }

    public String getMysqlPassword() {
        return properties.getProperty("MYSQLPWD");
    }

    public int getGlobalWait() {
        return Integer.parseInt(properties.getProperty("GLOBALWAIT"));
    }

    public String getFieldsVerificationExcelName() {
        return properties.getProperty("FILE_VERIFICATION_EXCEL");
    }
}
