package Scrapper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Scrapper {

    public static void main(String[] args) throws Exception {
        Document doc = Jsoup.connect("https://books.toscrape.com")
                .userAgent("Mozilla/5.0 (compatible; MyScraper/1.0)")
                .timeout(10_000)
                .get();

        String title = doc.title();
        System.out.println("Title: " + title);

        Elements links = doc.select("a[href]");
        for (Element link : links) {
            System.out.println(link.text() + " -> " + link.attr("abs:href"));
        }
    }
}
