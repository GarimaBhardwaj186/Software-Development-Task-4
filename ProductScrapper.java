import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import com.opencsv.CSVWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProductScrapper {
    public static void main(String[] args) {
        String url = "https://webscraper.io/test-sites/e-commerce/static/computers/laptops";
        List<String[]> dataLines = new ArrayList<>();

        // Header for CSV
        dataLines.add(new String[]{"Product Name", "Price", "Rating"});

        try {
            // Connect and fetch the webpage
            Document doc = Jsoup.connect(url).get();

            // Select product containers
            Elements products = doc.select(".thumbnail");

            for (Element product : products) {
                String name = product.select(".title").attr("title");
                String price = product.select(".price").text();
                String rating = product.select(".ratings p[data-rating]").attr("data-rating");

                // If rating not found, fallback to stars
                if (rating.isEmpty()) {
                    rating = String.valueOf(product.select(".ratings span.glyphicon-star").size());
                }

                dataLines.add(new String[]{name, price, rating});
            }

            // Write to CSV file
            CSVWriter writer = new CSVWriter(new FileWriter("products.csv"));
            writer.writeAll(dataLines);
            writer.close();

            System.out.println("Scraping completed. Data saved to products.csv");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
