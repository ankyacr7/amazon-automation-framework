package com.amazon.basetest;

import org.openqa.selenium.WebDriver;

public class LocalDriver {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver get() { return driver.get(); }
    public static void set(WebDriver driverInstance) { driver.set(driverInstance); }
    public static void remove() { driver.remove(); }
}
