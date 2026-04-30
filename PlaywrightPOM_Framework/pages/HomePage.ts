import { Page ,Locator } from "playwright/test";
import { Wrapper } from "../wrapper/Wrapper.js";

export class HomePage extends Wrapper{
    page : Page ;
    leadButton : Locator ;
    contactButton : Locator ;
   

    constructor(page : Page){
        super(page);
        this.page= page ;
        this.leadButton = this.page.locator("//a[text()='Leads']").first();
        this.contactButton = this.page.locator("//a[text()='Contacts']");
       

    }

   async navigateToHomePage() {
    let expectedTitle: string  = await this.getTitle();
    await this.validateByTitle(expectedTitle);
}

    async navigateToLeads(){
        await this.click(this.leadButton);
        
    }
    async validateLeadButton(){
        await this.isEnabled(this.leadButton);
        await this.isVisible(this.leadButton);
    }


    async navigateToContact(){
        await this.click(this.contactButton);
    }
    
    async ValidateContactButton(){
     await this.isEnabled(this.contactButton);
     await this.isVisible(this.contactButton);

    }
        
    }






