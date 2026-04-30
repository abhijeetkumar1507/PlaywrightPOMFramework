import { chromium, Locator,Page,BrowserContext, FrameLocator, Frame,Browser,firefox,webkit} from "playwright/test";

export class Wrapper {
      browser!: Browser;
    context!: BrowserContext;
    page!: Page;
     
    constructor(page : Page){
      this.page = page ;
    }

    async click(locator : Locator){
    await locator.click();
     }

    async fill(element :Locator, value : string){
    await element.fill(value);
     }
    
    async getText(element : Locator): Promise<string | null>{
    return await element.textContent();
     }
   
    async getAtrribute(element : Locator, attributeName: string): Promise<string | null>{
    return await element.getAttribute(attributeName);
     }

    async getTitle(): Promise<string >{
    return await this.page.title();
     }


    async getUrl(page : Page): Promise<string >{
    return  this.page.url();
     }

    async isVisible(element: Locator): Promise<boolean> {
   // await element.waitFor({ state: 'visible', timeout: 5000 });
        return await element.isVisible();
     }

    async isEnabled(element : Locator):Promise<boolean>{
    // await element.waitFor({ state: 'visible', timeout: 5000 });
        return await element.isEnabled();
     }


    async hover(element:Locator){
    await element.hover();
     }

    async selectOption(element: Locator, value: string ){
    await element.selectOption(value);
     }

    async dragAndDrop(source: Locator, target: Locator){
    await source.dragTo(target)
     }

    async scrollIntoView(element: Element){
    element.scrollIntoView();
     }
    
    async windowHandle(title : string , context: BrowserContext ):Promise<Page|undefined>{
    let matchedPage: Page |undefined;;
      const pages : Page[] =  context.pages();
      for(const page of pages){
        if((await page.title()).includes(title)){
        await   page.bringToFront();
        matchedPage = page ;
        break ;
      
         }
      }
      return matchedPage;
    } 
    
    async switchToFrame(page: Page, frameLocator : string ): Promise<FrameLocator>{
    return  this.page.frameLocator(frameLocator);
    }
    
    async mainFrame(page: Page):Promise<Frame>{
    return  this.page.mainFrame();
    }

   

    
    async launchBrowser(browserName: string): Promise<Page> {
        switch (browserName.toLowerCase()) {
            case "chromium":
                this.browser = await chromium.launch({
                    headless: false
                });
                break;

            case "firefox":
                this.browser = await firefox.launch({
                    headless: false
                });
                break;

            case "webkit":
                this.browser = await webkit.launch({
                    headless: false
                });
                break;

            default:
                throw new Error(`Unsupported browser: ${browserName}`);
        }

        this.context = await this.browser.newContext();
        this.page = await this.context.newPage();

        return this.page;
    }

     async closeBrowser(browser: Browser) {
        await this.browser.close();
     }

     async navigateTo(page: Page, url : string ){
     await this.page.goto(url);
     }

     async validateByText(element: Locator , expectedText: string ){
     if(await element.textContent()=== expectedText){
        console.log("Validation successful: Text matches expected value.");
     }else{
        console.log("Validation failed: Text does not match expected value.");
     }
     }

       async validateByTitle( expectedTitle: string ){
     if(await this.page.title()=== expectedTitle){
        console.log("Validation successful: Text matches expected value.");
     }else{
        console.log("Validation failed: Text does not match expected value.");
     }
     }

}
