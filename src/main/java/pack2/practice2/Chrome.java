package pack2.practice2;

public class Chrome implements Browser{
    @Override
    public void OpenBrowser() {
        System.out.println("Browser Opened");

    }

    @Override
    public void CloseBrowser() {
        System.out.println("Browser Closed");


    }

    @Override
    public void click() {

    }

    public static void main(String[] args) {
        Chrome c = new Chrome();
        c.OpenBrowser();
        c.CloseBrowser();
    }
}
