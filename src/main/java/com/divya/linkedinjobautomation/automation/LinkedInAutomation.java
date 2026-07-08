package com.divya.linkedinjobautomation.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LinkedInAutomation {

    public static void main(String[] args) throws Exception {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open LinkedIn Login
        driver.get("https://www.linkedin.com/login");

        System.out.println("--------------------------------");
        System.out.println("Please login manually.");
        System.out.println("After login, press ENTER here.");
        System.out.println("--------------------------------");

        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();

        // Open Search Page
        driver.get("https://www.linkedin.com/search/results/content/?keywords=Java%20Developer%20Contract");

        Thread.sleep(5000);

        System.out.println("Current Page : " + driver.getTitle());

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll 5 times
        for (int i = 0; i < 5; i++) {

            js.executeScript("window.scrollBy(0,1200)");

            Thread.sleep(3000);

        }

        // Get all articles(posts)
        List<WebElement> posts = driver.findElements(By.tagName("article"));

        System.out.println("Posts Found : " + posts.size());

        Pattern pattern = Pattern.compile(
                "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}"
        );

        System.out.println("\n============== POSTS ==============\n");

        int count = 1;

        for (WebElement post : posts) {

            String text = post.getText();

            System.out.println("--------------------------------");
            System.out.println("POST " + count++);
            System.out.println("--------------------------------");
            System.out.println(text);

            Matcher matcher = pattern.matcher(text);

            while (matcher.find()) {

                System.out.println("Recruiter Email : " + matcher.group());

            }

            System.out.println();

        }

        System.out.println("Automation Completed.");

        driver.quit();
    }
}