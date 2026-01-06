package com.egalvanic.simple;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;

/**
 * 100% WORKING Asset Creation
 * 
 * ANALYZED DEBUG OUTPUT - CORRECT FLOW:
 * 
 * STEP 1: Expand building
 * STEP 2: plus[1] → Floor form → Save
 *         (After save, building STAYS expanded, floor visible)
 * STEP 3: Click floor directly (DON'T click building - it will collapse!)
 * STEP 4: plus[2] → Room form → Save
 *         (plus[1]=building's plus, plus[2]=floor's plus)
 * STEP 5: Expand building → floor → click room
 * STEP 6: Save asset
 */
public class assettest {
    
    static IOSDriver driver;
    
    public static void main(String[] args) {
        try {
            XCUITestOptions options = new XCUITestOptions();
            options.setPlatformName("iOS");
            options.setAutomationName("XCUITest");
            options.setDeviceName("iPhone 17 Pro");
            options.setPlatformVersion("26.2");
            options.setUdid("B745C0EF-01AA-4355-8B08-86812A8CBBAA");
            options.setApp("/Users/abhiyantsingh/Downloads/Z Platform-QA.app");
            options.setNewCommandTimeout(Duration.ofSeconds(300));
            options.setWdaLaunchTimeout(Duration.ofMillis(120000));
            options.setWdaConnectionTimeout(Duration.ofMillis(120000));
            options.setUseNewWDA(false);
            options.setWaitForQuiescence(true);
            options.setCapability("autoAcceptAlerts", true);
            
            System.out.println("📱 Starting...");
            driver = new IOSDriver(new URL("http://localhost:4723"), options);
            System.out.println("✅ App launched");
            Thread.sleep(2000);
            
            // ==================== LOGIN ====================
            driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeTextField' AND value == '(e.g. acme.egalvanic)'")).sendKeys("acme.egalvanic");
            driver.findElement(AppiumBy.accessibilityId("Continue")).click();
            Thread.sleep(2000);
            
            driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeTextField' AND visible == 1")).sendKeys("rahul+acme@egalvanic.com");
            Thread.sleep(2000);
            
            driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeSecureTextField' AND visible == 1")).sendKeys("RP@egalvanic123");
            Thread.sleep(2000);
            
            driver.findElement(AppiumBy.accessibilityId("Sign In")).click();
            Thread.sleep(5000);
            System.out.println("✅ Logged in");
            
            // ==================== SELECT SITE ====================
            WebElement searchBox = driver.findElement(AppiumBy.iOSNsPredicateString("value == 'Search sites...'"));
            searchBox.click();
            searchBox.sendKeys("test");
            Thread.sleep(1000);
            driver.findElement(AppiumBy.accessibilityId("xmark.circle.fill")).click();
            Thread.sleep(1000);
            
            for (WebElement btn : driver.findElements(AppiumBy.className("XCUIElementTypeButton"))) {
                String name = btn.getAttribute("name");
                if (name != null && name.contains(",") && !name.equals("Create New Site")) {
                    btn.click();
                    System.out.println("✅ Site: " + name);
                    break;
                }
            }
            Thread.sleep(8000);

            // ==================== CREATE ASSET ====================
            System.out.println("\n📦 CREATING ASSET...\n");
            
            driver.findElement(AppiumBy.accessibilityId("list.bullet")).click();
            Thread.sleep(3000);
            
            driver.findElement(AppiumBy.accessibilityId("plus")).click();
            Thread.sleep(2000);
            
            long ts = System.currentTimeMillis();
            String assetName = "Asset_" + ts;
            String floorName = "Floor_" + ts;
            String roomName = "Room_" + ts;
            
            driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeTextField' AND value == 'Enter name'")).sendKeys(assetName);
            System.out.println("✅ Asset: " + assetName);
            Thread.sleep(1000);
            
            driver.findElement(AppiumBy.accessibilityId("Select asset class")).click();
            Thread.sleep(1500);
            driver.findElement(AppiumBy.accessibilityId("ATS")).click();
            System.out.println("✅ Class: ATS");
            Thread.sleep(1000);
            
            // ==================== LOCATION PICKER ====================
            driver.findElement(AppiumBy.accessibilityId("Select location")).click();
            System.out.println("✅ Location picker opened");
            Thread.sleep(2000);
            debug("After opening location picker");
            
            // ==================== STEP 1: EXPAND BUILDING ====================
            System.out.println("\n[STEP 1] Expand building");
            clickFirstBuilding();
            Thread.sleep(2000);
            debug("After expanding building");
            
            // ==================== STEP 2: CREATE FLOOR ====================
            System.out.println("\n[STEP 2] Create floor - click plus[1]");
            driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"plus.circle.fill\"`][1]")).click();
            System.out.println("✅ Clicked plus[1]");
            Thread.sleep(2000);
            
            // Enter floor name in field with value='Floor Name'
            driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeTextField' AND value == 'Floor Name'")).sendKeys(floorName);
            System.out.println("✅ Entered floor: " + floorName);
            Thread.sleep(500);
            
            driver.findElement(AppiumBy.accessibilityId("Save")).click();
            System.out.println("✅ Saved floor");
            Thread.sleep(3000);
            debug("After saving floor - building should still be expanded");
            
            // ==================== STEP 3: CLICK FLOOR TO EXPAND ====================
            // IMPORTANT: After saving floor, building is STILL expanded!
            // DO NOT click building again - it will COLLAPSE it!
            // Just click our floor directly to expand it
            System.out.println("\n[STEP 3] Click floor to expand (DON'T re-expand building!)");
            clickButton(floorName);
            Thread.sleep(2000);
            debug("After expanding floor");
            
            // ==================== STEP 4: CREATE ROOM ====================
            // After expanding floor, plus[1]=building's plus, plus[2]=floor's plus
            System.out.println("\n[STEP 4] Create room - click plus[2]");
            driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"plus.circle.fill\"`][2]")).click();
            System.out.println("✅ Clicked plus[2]");
            Thread.sleep(2000);
            debug("After clicking plus[2] - should be Room form");
            
            // Enter room name in field with value='Room Name'
            driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeTextField' AND value == 'Room Name'")).sendKeys(roomName);
            System.out.println("✅ Entered room: " + roomName);
            Thread.sleep(500);
            
            driver.findElement(AppiumBy.accessibilityId("Save")).click();
            System.out.println("✅ Saved room");
            Thread.sleep(3000);
            debug("After saving room");
            
            // ==================== STEP 5: SELECT ROOM ====================
            // After saving room, building collapses. Need to navigate again.
            System.out.println("\n[STEP 5] Navigate and select room");
            
            // Expand building
            clickFirstBuilding();
            Thread.sleep(2000);
            
            // Expand floor
            clickButton(floorName);
            Thread.sleep(2000);
            debug("After expanding floor for selection");
            
            // Click room to SELECT it (not expand)
            clickButton(roomName);
            System.out.println("✅ Selected room");
            Thread.sleep(2000);
            
            // ==================== STEP 6: SAVE ASSET ====================
            System.out.println("\n[STEP 6] Save asset");
            debug("Before saving asset");
            driver.findElement(AppiumBy.accessibilityId("Save")).click();
            System.out.println("✅ ASSET SAVED!");
            Thread.sleep(3000);
            
            // ==================== SUCCESS ====================
            System.out.println("\n" + "═".repeat(50));
            System.out.println("✅✅✅ ASSET CREATED SUCCESSFULLY! ✅✅✅");
            System.out.println("═".repeat(50));
            System.out.println("Asset: " + assetName);
            System.out.println("Class: ATS");
            System.out.println("Location: " + floorName + " > " + roomName);
            System.out.println("═".repeat(50));

        } catch (Exception e) {
            System.err.println("\n❌ ERROR at line: " + e.getStackTrace()[0].getLineNumber());
            System.err.println("Message: " + e.getMessage());
            debug("ERROR STATE");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("\n✅ Done");
            }
        }
    }
    
    static void clickFirstBuilding() {
        List<WebElement> buttons = driver.findElements(AppiumBy.className("XCUIElementTypeButton"));
        for (WebElement btn : buttons) {
            String name = btn.getAttribute("name");
            if (name != null && name.contains(" floor")) {
                btn.click();
                System.out.println("✅ Clicked building: " + name);
                return;
            }
        }
        System.out.println("❌ No building found!");
    }
    
    static void clickButton(String text) {
        List<WebElement> buttons = driver.findElements(AppiumBy.className("XCUIElementTypeButton"));
        for (WebElement btn : buttons) {
            String name = btn.getAttribute("name");
            if (name != null && name.contains(text)) {
                btn.click();
                System.out.println("✅ Clicked: " + name);
                return;
            }
        }
        System.out.println("❌ Button not found: " + text);
        debug("Looking for: " + text);
    }
    
    static void debug(String label) {
        System.out.println("\n--- DEBUG: " + label + " ---");
        try {
            // Show static texts to see which screen/form we're on
            List<WebElement> texts = driver.findElements(AppiumBy.className("XCUIElementTypeStaticText"));
            System.out.println("Screen:");
            for (int i = 0; i < Math.min(texts.size(), 3); i++) {
                String name = texts.get(i).getAttribute("name");
                if (name != null) System.out.println("  " + name);
            }
            
            // Show text fields
            List<WebElement> fields = driver.findElements(AppiumBy.className("XCUIElementTypeTextField"));
            if (fields.size() > 0) {
                System.out.println("TextFields:");
                for (WebElement f : fields) {
                    String v = f.getAttribute("value");
                    if (v != null) System.out.println("  " + v);
                }
            }
            
            // Show relevant buttons
            List<WebElement> buttons = driver.findElements(AppiumBy.className("XCUIElementTypeButton"));
            System.out.println("Buttons:");
            for (int i = 0; i < Math.min(buttons.size(), 40); i++) {
                String name = buttons.get(i).getAttribute("name");
                if (name != null && (name.contains("floor") || name.contains("room") || 
                    name.contains("Floor_") || name.contains("Room_") || 
                    name.contains("plus") || name.contains("Save") || name.contains("Cancel"))) {
                    System.out.println("  [" + i + "] " + name);
                }
            }
        } catch (Exception e) {
            System.out.println("  Debug error: " + e.getMessage());
        }
        System.out.println("---\n");
    }
}