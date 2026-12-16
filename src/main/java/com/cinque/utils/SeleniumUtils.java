package com.cinque.utils;

import com.cinque.enums.Mode;
import com.cinque.reports.ExtentLogger;
import com.cinque.config.Configfactory;
import com.cinque.driver.DriverManager;
import com.cinque.enums.WaitType;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

import static com.cinque.enums.WaitType.*;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class SeleniumUtils {

    public static void waitForElementToDisappear(By locator) {

        boolean elementAppeared = false;
        try {
            getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
            elementAppeared = true;
        } catch (TimeoutException ignored) {}

        if (elementAppeared) {
            try {
                getWait().until(
                        ExpectedConditions.invisibilityOfElementLocated(locator)
                );
            } catch (TimeoutException e) {}
        }
    }
    public static String getCurrentAreaValue(By locator){
        getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
        return DriverManager.getDriver().findElement(locator).getAttribute("aria-valuemax");
    }

    public static void waitForSleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
        }
    }

    private static final int WAIT_TIME = Math.toIntExact(Configfactory.getConfig().timeout());

    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(WAIT_TIME));
    }

    private static By dropDownsearch = By.xpath("//input[@role='searchbox']");

    private static By dropDownOptions(String value) {
        return By.xpath("//li[@role='option'][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + value.toLowerCase() + "')]");
    }
    public static void selectMultiDropDown(By by, String panelId, String value) {

        PrimeMultiSelect.select(
                DriverManager.getDriver(),
                getWait(),
                by,
                panelId,
                value
        );
    }
    public final class PrimeMultiSelect {
        private PrimeMultiSelect() {}


        /** A nonblank cell defines the complete selection. Reuse the project's wait unchanged. */
        public static void select(WebDriver driver, Wait<WebDriver> wait, By trigger,
                                  String panelId, String cell) {
            select(driver, wait, trigger, panelId, cell, Mode.EXACT);
        }

        /** Supports calls written for the original standalone helper. */
        public static void select(WebDriver driver, By trigger, String panelId, String cell, Mode mode) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.pollingEvery(Duration.ofMillis(100));
            select(driver, wait, trigger, panelId, cell, mode);
        }

        public static void select(WebDriver driver, Wait<WebDriver> wait, By trigger,
                                  String panelId, String cell, Mode mode) {
            if (cell == null || cell.isBlank()) return;
            Set<String> wanted = new LinkedHashSet<>();
            for (String label : cell.split(",")) {
                if (!label.isBlank()) wanted.add(label.strip().toUpperCase(Locale.ROOT));
            }
            if (wanted.isEmpty()) return;
            Objects.requireNonNull(mode, "Specify EXACT or ADD");

            until(wait, "Cannot open " + panelId, d -> {
                WebElement button = ExpectedConditions.elementToBeClickable(trigger).apply(d);
                if (button == null) return false;
                button.click();
                return true;
            });
            WebElement panel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(panelId)));
            // Close on both success and failure. A close failure cannot hide a selection failure.
            Popup popup = () -> {
                new Actions(driver).sendKeys(Keys.ESCAPE).perform();
                wait.until(ExpectedConditions.invisibilityOf(panel));
            };
            try (popup) {
                synchronize(wait, panelId, wanted, mode);
            }
        }
        private static void synchronize(Wait<WebDriver> wait, String panelId, Set<String> wanted, Mode mode) {
            Map<String, Option> initial = until(wait, panelId + " - expected options " + wanted, d -> {
                Map<String, Option> rows = read(d, panelId);
                return rows.keySet().containsAll(wanted) ? rows : null;
            });

            // Validate the whole change before clearing anything. Remove extras before adding.
            List<String> changes = new ArrayList<>();
            List<String> add = new ArrayList<>();
            for (var entry : initial.entrySet()) {
                String name = entry.getKey();
                Option option = entry.getValue();
                if (mode == Mode.ADD && option.selected()) wanted.add(name);
                if (option.selected() == wanted.contains(name)) continue;
                option.checkEnabled();
                (option.selected() ? changes : add).add(name);
            }
            changes.addAll(add);
            Map<String, Option> current = initial;
            for (String name : changes) {
                boolean target = wanted.contains(name);
                Option row = current.get(name);
                if (row.selected() == target) continue;
                try {
                    row.click();
                } catch (StaleElementReferenceException | ElementClickInterceptedException transientFailure) {
                    // Only a failed interaction is retried. Recheck the current state before clicking.
                    until(wait, panelId + " - cannot change " + name, d -> {
                        Option fresh = read(d, panelId).get(name);
                        if (fresh == null) return false;
                        if (fresh.selected() != target) fresh.click();
                        return true;
                    });
                }
                // Poll without clicking. The confirmed result supplies fresh rows for the next change.
                current = until(wait, panelId + " - expected " + name + " selected=" + target, d -> {
                    Map<String, Option> rows = read(d, panelId);
                    return rows.keySet().containsAll(initial.keySet()) && rows.get(name).selected() == target
                            ? rows : null;
                });
            }

            if (!matches(current, wanted)) {
                until(wait, panelId + " - incorrect final selection, expected " + wanted,
                        d -> matches(read(d, panelId), wanted));
            }
        }

        private static boolean matches(Map<String, Option> rows, Set<String> wanted) {
            return rows.keySet().containsAll(wanted) && rows.entrySet().stream()
                    .allMatch(e -> e.getValue().selected() == wanted.contains(e.getKey()));
        }
        // Read the entire panel in one browser command. All clicks are native Selenium clicks.
        private static final String READ_OPTIONS = """
            const panel = document.getElementById(arguments[0]);
            if (!panel || !panel.getClientRects().length) return [];
            const filter = panel.querySelector('.p-multiselect-header input:not([type="checkbox"]):not([type="hidden"])');
            if (filter && filter.value.trim()) return [];
            const rows = panel.querySelectorAll(
                'ul[role="listbox"][aria-multiselectable="true"] li[role="option"][aria-label]');
            if (rows.length && Number(rows[0].getAttribute('aria-setsize')) > rows.length) return [];
            return Array.from(rows, li => ({
                label: li.getAttribute('aria-label'),
                state: li.getAttribute('aria-selected') ?? li.getAttribute('aria-checked'),
                disabled: li.getAttribute('data-p-disabled') === 'true' || li.getAttribute('aria-disabled') === 'true',
                element: li
            }));
            """;

        @SuppressWarnings("unchecked")
        private static Map<String, Option> read(WebDriver driver, String panelId) {
            var data = (List<Map<String, Object>>) ((JavascriptExecutor) driver).executeScript(READ_OPTIONS, panelId);
            Map<String, Option> rows = new LinkedHashMap<>();
            for (var item : data) {
                String label = ((String) item.get("label")).strip();
                String state = (String) item.get("state");
                if (!"true".equals(state) && !"false".equals(state)) {
                    throw new IllegalStateException(panelId + " - unknown checkbox state for " + label);
                }
                Option row = new Option(label, (WebElement) item.get("element"), Boolean.parseBoolean(state),
                        Boolean.TRUE.equals(item.get("disabled")));
                if (rows.put(label.toUpperCase(Locale.ROOT), row) != null) {
                    throw new IllegalArgumentException(panelId + " - duplicate option " + label);
                }
            }
            return rows;
        }

        private static <T> T until(Wait<WebDriver> wait, String message, Function<WebDriver, T> condition) {
            try {
                return wait.until(d -> {
                    try {
                        return condition.apply(d);
                    } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                        return null; // Re-read the row and its state after an Angular redraw or animation.
                    }
                });
            } catch (TimeoutException e) {
                throw new TimeoutException(message, e);
            }
        }

        private record Option(String label, WebElement element, boolean selected, boolean disabled) {
            void checkEnabled() {
                if (disabled) throw new IllegalStateException("Disabled option: " + label);
            }
            void click() {
                checkEnabled();
                element.click();
            }
        }

        @FunctionalInterface
        private interface Popup extends AutoCloseable {
            @Override void close();
        }
    }
        public static void selectDropDown(By by, String value) {

        WebDriver driver = DriverManager.getDriver();

        WebElement dropdown = getWait().until(elementToBeClickable(by));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown);
        waitForSleep(50);

        WebElement trigger = dropdown.findElement(By.cssSelector(".p-dropdown-trigger"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", trigger);
        waitForSleep(50);

        WebElement filterInput = getWait().until(
                visibilityOfElementLocated(By.cssSelector(".p-dropdown-panel .p-dropdown-filter"))
        );

        filterInput.click();
        waitForSleep(50);
        filterInput.sendKeys(value.toUpperCase());
        waitForSleep(50);

        By option = By.xpath(
                "//li[@role='option'][contains(" +
                        "translate(@aria-label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" +
                        value.toLowerCase() +
                        "')]"
        );

        WebElement element = getWait().until(visibilityOfElementLocated(option));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

    }

    public static void selectDropdownWithRetry(By by, String value) {

        int attempts = 0;

        while (attempts < 3) {
            try {
                selectDropDown(by, value);
                return;
            } catch (Exception e) {
                attempts++;
                System.out.println("Retrying " + by + " dropdown: " + value);
            }
        }

       throw new RuntimeException("Dropdown selection failed for: " + value);
    }

    public static void selectDropdown(By dropdown, String value) {
        click(dropdown, CLICKABLE);
        click(dropDownOptions(value.trim()), CLICKABLE);
    }

    public static boolean isNotBlank(String value) {
        return StringUtils.isNotBlank(value);
    }

    public static void click(By by, WaitType waitType, String elementName) {
        WebElement element = waitFor(by, waitType);
        element.click();
        ExtentLogger.info(elementName + " clicked successfully");
    }

    public static void doubleClick(By by, WaitType waitType) {
        WebElement element = waitFor(by, waitType);
        Actions actions = new Actions(DriverManager.getDriver());
        actions.doubleClick(element).perform();
    }
    public static void click(By by, WaitType waitType) {
        WebElement element = waitFor(by, waitType);
        element.click();
    }

    public static void sendKeys(By by, String value, WaitType waitType, String elementname) {

        WebElement element = waitFor(by, waitType);
        if (value == null) {
            throw new IllegalArgumentException(elementname + " value is null");
        }
        element.clear();
        element.sendKeys(value);
        ExtentLogger.info(value + " is entered successfully in " + elementname);
    }
    public static void sendAmount(By by, String value, WaitType waitType, String elementName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(elementName + " value is blank");
        }

        BigDecimal expected = new BigDecimal(value.trim().replace(",", ""));
        WebElement input = waitFor(by, waitType);

        input.click();
        waitForSleep(500);
        input.sendKeys(Keys.CONTROL, "a");
        input.sendKeys(expected.toPlainString());
        String afterTyping = input.getDomProperty("value");

        WebDriver browser = ((WrapsDriver) input).getWrappedDriver();
        WebElement focused = browser.switchTo().activeElement();

        if (!input.equals(focused)) {
            throw new AssertionError(elementName + " lost focus before Tab. Focus is on "
                    + focused.getTagName() + "#" + focused.getDomAttribute("id"));
        }

        new Actions(browser).sendKeys(Keys.TAB).perform();
        String afterTab = waitFor(by, waitType).getDomProperty("value");

        if (afterTab == null || afterTab.isBlank()
                || expected.compareTo(new BigDecimal(afterTab.trim().replace(",", ""))) != 0) {
            throw new AssertionError(elementName + " expected [" + expected.toPlainString()
                    + "], after typing [" + afterTyping + "], after Tab [" + afterTab + "]");
        }

        ExtentLogger.info(elementName + " verified as " + afterTab);
    }

    private static void handleCalendarIfPresent() {
        try {
            List<WebElement> calendars = DriverManager.getDriver()
                    .findElements(By.cssSelector(".p-datepicker"));

            if (!calendars.isEmpty() && calendars.get(0).isDisplayed()) {

                DriverManager.getDriver().switchTo().activeElement().sendKeys(Keys.TAB);
                DriverManager.getDriver().findElement(By.tagName("body")).click();
            }

        } catch (Exception e) {
        }
    }

    public static void enterDate(By by, String value, WaitType waitType) {
        WebElement element = waitFor(by, waitType);
        element.clear();
        element.sendKeys(value);
        element.sendKeys(Keys.TAB);
    }

    public static boolean isDisplayed(By by) {
        return DriverManager.getDriver().findElement(by).isDisplayed();

    }

    private static WebElement waitFor(By by, WaitType waitType) {

        switch (waitType) {
            case CLICKABLE:
                return getWait().until(elementToBeClickable(by));
            case VISIBLE:
                return getWait().until(visibilityOfElementLocated(by));
            case PRESENT:
                return getWait().until(ExpectedConditions.presenceOfElementLocated(by));
            default:
                throw new RuntimeException("Unsupported waiting type");
        }
    }

    public static void setToggle(By by, boolean desiredState) {

        WebElement toggle = getWait().until(elementToBeClickable(by));

        boolean currentState = getToggleState(toggle);
       // System.out.println("[Toggle] Current: " + currentState + " → Desired: " + desiredState);

        if (currentState == desiredState) {
          //  System.out.println("[Toggle] Already in desired state — skipping click.");
            return;
        }

        toggle.click();

        try {
            getWait().until(driver1 -> {
                WebElement freshToggle = driver1.findElement(by);
                return getToggleState(freshToggle) == desiredState;
            });
          //  System.out.println("[Toggle] Successfully switched to: " + desiredState);

        } catch (TimeoutException e) {
            // Take actual state at timeout — gives meaningful error
            WebElement freshToggle = DriverManager.getDriver().findElement(by);
            boolean actualState = getToggleState(freshToggle);
            throw new IllegalStateException(
                    String.format("[Toggle] Failed! Desired: %s | Actual: %s | Locator: %s",
                            desiredState, actualState, by)
            );
        }

    }
    private static boolean getToggleState(WebElement element) {
        Object state = ((JavascriptExecutor) DriverManager.getDriver()).executeScript(
                "var el = arguments[0];" +
                "function readAria(node) {" +
                "  if (!node) return null;" +
                "  var aria = node.getAttribute('aria-checked');" +
                "  return aria === null ? null : aria === 'true';" +
                "}" +
                "function readChecked(node) {" +
                "  if (!node || typeof node.checked !== 'boolean') return null;" +
                "  return node.checked;" +
                "}" +
                "function resolveInput(node) {" +
                "  if (!node) return null;" +
                "  if (node.matches('input[type=\"checkbox\"], input[role=\"switch\"], [role=\"switch\"]')) return node;" +
                "  return node.querySelector('input[type=\"checkbox\"], input[role=\"switch\"], [role=\"switch\"]');" +
                "}" +
                "var aria = readAria(el);" +
                "if (aria !== null) return aria;" +
                "var checked = readChecked(el);" +
                "if (checked !== null) return checked;" +
                "var input = resolveInput(el);" +
                "if (input) {" +
                "  aria = readAria(input);" +
                "  if (aria !== null) return aria;" +
                "  checked = readChecked(input);" +
                "  if (checked !== null) return checked;" +
                "}" +
                "var root = el.closest('.p-inputswitch, .form-check, .form-switch');" +
                "if (root && root.classList.contains('p-inputswitch-checked')) return true;" +
                "return false;",
                element
        );
        return Boolean.TRUE.equals(state);
    }
}


