package com.parabank.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BankingOperationsTest extends BaseTest {

    @Test
    public void verifyEndToEndCheckout() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();

        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("Satish");
        driver.findElement(By.id("last-name")).sendKeys("Soraganvi");
        driver.findElement(By.id("postal-code")).sendKeys("587313");
        driver.findElement(By.id("continue")).click();

        driver.findElement(By.id("finish")).click();
        String confirmation = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(confirmation, "Thank you for your order!", "Order confirmation message mismatch!");
    }
}