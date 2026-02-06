package org.saucedemo.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import org.saucedemo.enums.LocatorStrategy;

import java.nio.file.Path;
import java.util.*;

public class BasePage {

    Page page;

    public BasePage(Page page) {
        this.page = page;
    }


    public void click(String selector) {
        this.page.click(selector);
    }
    
    public void click(Locator locator){
        locator.click();
    }
    
    public void press(String selector, String command) {
        this.page.press(selector, command);
    }
    
    public void press(Locator locator, String command){
        locator.press(command);
    }

    public void pressSequentially(String selector, String text, double delay) {
        this.page.locator(selector).pressSequentially(text, new Locator.PressSequentiallyOptions().setDelay(delay));
    }
    
    public void pressSequentially(Locator locator, String text, double delay){
        locator.pressSequentially(text, new Locator.PressSequentiallyOptions().setDelay(delay));
    }

    public void screenshot(String name) {
        this.page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Path.of("./screenshots/" + name+".png")));
    }

    public void select_option(String selector, String option){
        this.page.selectOption(selector, option);
    }

    public void selectOption(Locator locator, String values){
        locator.selectOption(values);
    }

    public void select_multiple_option(String selector, String[] options){
        this.page.selectOption(selector, options);
    }

    public void acceptAlert(){
        this.page.onDialog(Dialog::accept);
    }

    public void dismissAlert(){
        this.page.onDialog(Dialog::dismiss);
    }

    public void hover(String selector, double timeout){
        this.page.hover(selector, new Page.HoverOptions().setTimeout(timeout));
    }

    public void rightClick(String selector){
       BoundingBox selectorLocation=this.page.locator(selector).boundingBox();
        this.page.mouse().click(selectorLocation.x, selectorLocation.y, new Mouse.ClickOptions().setButton(MouseButton.RIGHT));
    }

    public void doubleClick(String selector){
        this.page.dblclick(selector);
    }

    public Page switchToPage(BrowserContext context, String pageTitle){
        List<Page> pages = context.pages();
        for(Page page: pages){
            if(page.title().contains(pageTitle)){
                return page;
            }
        }
        return null;
    }

    public Frame switchToFrame(String name){
        return this.page.frame(name);
    }
    
    public String getText(Locator locator){
       return locator.innerText();
    }
    
    public List<String> getAllText(Locator locator){
        return locator.allInnerTexts();
    }

    public void typeText(Locator locator, String value){
        locator.fill(value);
    }

    public void typeTextSequentially(Locator locator, String value, double delay){
        locator.pressSequentially(value, new Locator.PressSequentiallyOptions().setDelay(delay));
    }

    public void waitForLocator(String selector, double timeout){
        page.waitForSelector(selector, new Page.WaitForSelectorOptions().setTimeout(timeout));
    }

    public void switchToMainFrame(){
        page.mainFrame();
    }

    public Locator getLocator(LocatorStrategy strategy, String text) {
        return switch (strategy) {
            case BY_TEXT -> this.page.getByText(text);
            case BY_TITLE -> this.page.getByTitle(text);
            case BY_PLACEHOLDER -> this.page.getByPlaceholder(text);
            case BY_LABEL -> this.page.getByLabel(text);
            case BY_ALT_TEXT -> this.page.getByAltText(text);
        };
    }

    public Locator getLocator(String selector) {
        return this.page.locator(selector);
    }

    public void mock_api_response(String api_url, String body) {
        this.page.route(api_url, route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(200)
                .setContentType("application/json")
                .setBody(body)));
    }

}
