import { HomePage } from "../pages/HomePage.js";
import { LoginPage } from "../pages/LoginPage.js";
import{ConctactLandingPage} from"../pages/ContactCreationPage.js";
import { test } from "@playwright/test";

test("Login Test", async ({ page }) => {
    const loginPage: LoginPage  = new LoginPage(page);
    await loginPage.login("admin", "admin");
});

test("navigate to homePage and click to leads ",async ({page})=>{
const homePage : HomePage  =  new HomePage(page);
 const loginPage: LoginPage  = new LoginPage(page);
 await loginPage.login("admin", "admin");
 await homePage.navigateToHomePage();
 await homePage.ValidateContactButton();
 await homePage.navigateToContact();
});

test("navigate to contact page", async({page}) =>{
const homePage : HomePage  =  new HomePage(page);
 const loginPage: LoginPage  = new LoginPage(page);
const contactPage : ConctactLandingPage =  new ConctactLandingPage(page);
 await loginPage.login("admin", "admin");
 await homePage.navigateToHomePage();
 await homePage.ValidateContactButton();
 await homePage.navigateToContact();
 await contactPage.validateContactPage();
 await contactPage.validateContactCreationButton();
 await contactPage.navigetToContactCreationPage();


})
