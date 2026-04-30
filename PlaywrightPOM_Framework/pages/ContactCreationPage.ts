import { Page,Locator  } from "playwright";
import { Wrapper } from "../wrapper/Wrapper.js";

export class ConctactLandingPage extends Wrapper {
page : Page ;
contactCreateButton : Locator ;


constructor(page : Page ){
super(page);
this.page = page ;
this.contactCreateButton = this.page.locator("//img[@title='Create Contact...']");


}

async validateContactPage(){
 let expectedTitle : string =  await  this.getTitle();
 await  this.validateByTitle(expectedTitle);
  }

async validateContactCreationButton(){
    this.isEnabled(this.contactCreateButton);
    this.isVisible(this.contactCreateButton);
 }

async navigetToContactCreationPage(){
this.click(this.contactCreateButton);

}



}
