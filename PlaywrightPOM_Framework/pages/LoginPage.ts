import { Page,Locator, chromium } from "playwright/test";
import { Wrapper } from "../wrapper/Wrapper.js";
export class LoginPage extends Wrapper {
     page : Page ;
    userName : Locator ;
    userPassword : Locator ;
    loginButton : Locator ;

    constructor(page : Page){
         super(page);
        this.page = page;
        this.userName = this.page.locator("//input[@name='user_name']");
        this.userPassword= this.page.locator("//input[@name='user_password']");
        this.loginButton= this.page.locator("//input[@id='submitButton']");
    }

    async login(username : string , userpassword : string ){
            await this.navigateTo(this.page,"http://localhost:8889/");
            await this.fill(this.userName,username);
            await this.fill(this.userPassword,userpassword);
            await this.click(this.loginButton);
            await this.page.waitForTimeout(10000);
    
    }

    


}
