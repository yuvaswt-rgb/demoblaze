package com.base;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public abstract class java {
    public static WebDriver driver;

    protected static WebDriver browserLaunch(String browserName) {
        try {
            if (browserName.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browserName.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browserName.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            }
        } catch (Exception e) {
            Assert.fail("Failed to launch browser: " + e.getMessage());
        }
        driver.manage().window().maximize();
        return driver;
        protected static void launchUrl(String url) {
            try {
                driver.get(url);
            } catch (Exception e) {
                Assert.fail("Failed to launch URL: " + e.getMessage());
            }
        }
        protected static void passInput(WebElement String value){
        try{
            element.sendkeys (value);
        }catch (Exception e) {
            Assert.fail("failed to pass input:" + e.getMessage()):
        }
            protected static void clickElement(WebElement element) {
                try {
                    element.click();
                } catch (Exception e) {
                    Assert.fail("Failed to launch URL: " + e.getMessage());
                }
            }

            protected static void clearInput(WebElement element) {
                try {
                    element.clear();
                } catch (Exception e) {
                    Assert.fail("Failed to clear input: " + e.getMessage());
                }
            }

            protected static void submitElement(WebElement element) {
                try {
                    element.submit();
                } catch (Exception e) {
                    Assert.fail("Failed to submit element: " + e.getMessage());
                }
            }

            protected static void selectOptions(WebElement element, String type, String value) {
                Select select = new Select(element);
                try {
                    if (type.equalsIgnoreCase("value")) {
                        select.selectByValue(value);
                    } else if (type.equalsIgnoreCase("visibletext")) {
                        select.selectByVisibleText(value);
                    } else if (type.equalsIgnoreCase("index")) {
                        select.selectByIndex(Integer.parseInt(value));
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to select option: " + e.getMessage());
                }
            }

            protected static void deselectOptions(WebElement element, String type, String value) {
                Select select = new Select(element);
                try {
                    if (type.equalsIgnoreCase("value")) {
                        select.deselectByValue(value);
                    } else if (type.equalsIgnoreCase("visibletext")) {
                        select.deselectByVisibleText(value);
                    } else if (type.equalsIgnoreCase("index")) {
                        select.deselectByIndex(Integer.parseInt(value));
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to deselect option: " + e.getMessage());
                }
            }

            protected static void getOptions(WebElement element, String type) {
                Select select = new Select(element);
                try {
                    if (type.equalsIgnoreCase("alloptions")) {
                        List<WebElement> allOptions = select.getOptions();
                        for (WebElement option : allOptions) {
                            System.out.println(option.getText());
                        }
                    } else if (type.equalsIgnoreCase("allselectedoptions")) {
                        List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
                        for (WebElement option : allSelectedOptions) {
                            System.out.println(option.getText());
                        }
                    } else if (type.equalsIgnoreCase("firstselectedoption")) {
                        WebElement firstSelectedOption = select.getFirstSelectedOption();
                        System.out.println(firstSelectedOption.getText());
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to get options: " + e.getMessage());
                }
            }

            protected static void isMultipleMethod(WebElement element, String type) {
                Select select = new Select(element);
                try {
                    select.isMultiple();
                } catch (Exception e) {
                    Assert.fail("Failed to check isMultiple or not: " + e.getMessage());
                }
            }

            protected static void navigateTo(String url) {
                try {
                    driver.navigate().to(url);
                } catch (Exception e) {
                    Assert.fail("Failed to navigate to url: " + e.getMessage());
                }
            }

            protected static void navigateRefresh() {
                try {
                    driver.navigate().refresh();
                } catch (Exception e) {
                    Assert.fail("Failed to refresh page: " + e.getMessage());
                }
            }

            protected static void navigateForward() {
                try {
                    driver.navigate().forward();
                } catch (Exception e) {
                    Assert.fail("Failed to navigate forward: " + e.getMessage());
                }
            }

            protected static void navigateBack() {
                try {
                    driver.navigate().back();
                } catch (Exception e) {
                    Assert.fail("Failed to navigate back: " + e.getMessage());
                }
            }

            protected static void windowHandles(int num) {
                try {
                    List<String> allWindow = new ArrayList<>(driver.getWindowHandles());
                    driver.switchTo().window(allWindow.get(num));
                } catch (Exception e) {
                    Assert.fail("Failed to Switch window: " + e.getMessage());
                }
            }

            protected static void alertWindow(String value) {
                try {
                    if (value.equalsIgnoreCase("accept")) {
                        driver.switchTo().alert().accept();
                    } else if (value.equalsIgnoreCase("dismiss")) {
                        driver.switchTo().alert().dismiss();
                    } else if (value.equalsIgnoreCase("gettext")) {
                        String alertText = driver.switchTo().alert().getText();
                        System.out.println(alertText);
                    } else if (value.equalsIgnoreCase("sendkeys")) {
                        driver.switchTo().alert().sendKeys(value);
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to handle alert window: " + e.getMessage());
                }
            }

            protected static void actionMethod(WebElement element,String type) {
                Actions action = new Actions(driver);
                try {
                    if (type.equalsIgnoreCase("click")) {
                        action.click(element).build().perform();
                    } else if (type.equalsIgnoreCase("doubleclick")) {
                        action.doubleClick(element).build().perform();
                    } else if (type.equalsIgnoreCase("rightclick")) {
                        action.contextClick(element).build().perform();
                    } else if (type.equalsIgnoreCase("movetoelement")) {
                        action.moveToElement(element).build().perform();
                    } else if (type.equalsIgnoreCase("clickandhold")) {
                        action.clickAndHold(element).build().perform();
                    } else if (type.equalsIgnoreCase("release")) {
                        action.release(element).build().perform();
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to perform action: " + e.getMessage());
                }
            }
            protected static void dragAndDrop(WebElement source,WebElement target){
                try{
                    Actions action = new Actions(driver);
                    action.dragAndDrop(source,target).perform();
                } catch (Exception e) {
                    Assert.fail("Failed to perform drag and drop:"+e.getMessage());
                }
            }

            protected static void robotMethod( int keycode) throws AWTException {
                Robot robot = new Robot();
                try {
                    robot.keyPress(keycode);
                } catch (Exception e) {
                    Assert.fail("Failed to execute robot: " + e.getMessage());
                }
            }

            protected static void frameMethod(WebElement element, String type) {
                try {
                    if (type.equalsIgnoreCase("webelement")) {
                        driver.switchTo().frame(element);
                    } else if (type.equalsIgnoreCase("index")) {
                        driver.switchTo().frame(element);
                    } else if (type.equalsIgnoreCase("nameorid")) {
                        driver.switchTo().frame(element);
                    } else if (type.equalsIgnoreCase("defaultcontent")) {
                        driver.switchTo().defaultContent();
                    } else if (type.equalsIgnoreCase("parentframe")) {
                        driver.switchTo().parentFrame();
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to Switch frame: " + e.getMessage());
                }
            }

//    protected static void checkBoxMethod(WebElement element, String type) {
//        try {
//            if (type.equalsIgnoreCase("check")) {
//                if (!element.isSelected()) {
//                    element.click();
//                }
//            } else if (type.equalsIgnoreCase("uncheck")) {
//                if (element.isSelected()) {
//                    element.click();
//                }
//            }
//        } catch (Exception e) {
//            Assert.fail("Failed to handle checkbox: " + e.getMessage());
//        }
//    }

            protected static void elementValidation(WebElement element, String type) {
                try {
                    if (type.equalsIgnoreCase("displayed")) {
                        Assert.assertTrue("Element is not displayed", element.isDisplayed());
                    } else if (type.equalsIgnoreCase("enabled")) {
                        Assert.assertTrue("Element is not enabled", element.isEnabled());
                    } else if (type.equalsIgnoreCase("selected")) {
                        Assert.assertTrue("Element is not selected", element.isSelected());
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to validate element: " + e.getMessage());
                }
            }

            protected static void browserMethod(String type) {
                try {
                    if (type.equalsIgnoreCase("gettitle")) {
                        String title = driver.getTitle();
                        System.out.println(title);
                    } else if (type.equalsIgnoreCase("getcurrenturl")) {
                        String currentUrl = driver.getCurrentUrl();
                        System.out.println(currentUrl);
                    } else if (type.equalsIgnoreCase("getpagesource")) {
                        String pageSource = driver.getPageSource();
                        System.out.println(pageSource);
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to execute browser method: " + e.getMessage());
                }
            }

            protected static void getAttributeMethod(WebElement element, String attributeName) {
                try {
                    String attributeName1 = element.getAttribute("attributeName");
                    System.out.println(attributeName1);
                } catch (Exception e) {
                    Assert.fail("Failed to get attribute: " + e.getMessage());
                }
            }

            protected static void getTextMethod(WebElement element) {
                try {
                    String text = element.getText();
                    System.out.println(text);
                } catch (Exception e) {
                    Assert.fail("Failed to get text: " + e.getMessage());
                }
            }

            protected static void implicitWait(String type, int time) {
                try {
                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
                } catch (Exception e) {
                    Assert.fail("Failed to execute wait concept: " + e.getMessage());
                }
            }

            protected static void explicitWait(WebElement element, int time, String type) {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
                try {
                    if (type.equalsIgnoreCase("visibility")) {
                        wait.until(ExpectedConditions.visibilityOf(element));
                    } else if (type.equalsIgnoreCase("clickable")) {
                        wait.until(ExpectedConditions.elementToBeClickable(element));
                    } else if (type.equalsIgnoreCase("selected")) {
                        wait.until(ExpectedConditions.elementToBeSelected(element));
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to execute explicit wait concept: " + e.getMessage());
                }
            }

            protected static void fluentWaitMethod(WebElement element, int timeout, int pollingTime, String type) {
                FluentWait<WebDriver> wait = new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(timeout))
                        .pollingEvery(Duration.ofSeconds(pollingTime))
                        .ignoring(NoSuchElementException.class);
                try {
                    if (type.equalsIgnoreCase("visibility")) {
                        wait.until(ExpectedConditions.visibilityOf(element));
                    } else if (type.equalsIgnoreCase("clickable")) {
                        wait.until(ExpectedConditions.elementToBeClickable(element));
                    } else if (type.equalsIgnoreCase("selected")) {
                        wait.until(ExpectedConditions.elementToBeSelected(element));
                    }
                } catch (Exception e) {
                    Assert.fail("Failed to execute fluent wait: " + e.getMessage());
                }
            }

            protected static void scrollToElement(WebElement element) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", element);
            }

//    protected static void radioButtonMethod(WebElement element, String type) {
//        try {
//            if (type.equalsIgnoreCase("select")) {
//                if (!element.isSelected()) {
//                    element.click();
//                }
//            } else if (type.equalsIgnoreCase("deselect")) {
//                if (element.isSelected()) {
//                    element.click();
//                }
//            }
//        } catch (Exception e) {
//            Assert.fail("Failed to handle radio button: " + e.getMessage());
//        }
//    }
            public static void closeBrowser() {
                try {
                    driver.quit();
                } catch (Exception e) {
                    Assert.fail("Failed to close browser: " + e.getMessage());
                }
            }
        }


    }

            }
        }
    }