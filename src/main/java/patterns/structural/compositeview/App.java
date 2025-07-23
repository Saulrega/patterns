package patterns.structural.compositeview;

public class App {
    public static void main(String[] args) {
        WebPageView page = new WebPageView();
        page.add(new HeaderView());
        page.add(new ContentView());
        page.add(new FooterView());

        page.render();
    }
}
