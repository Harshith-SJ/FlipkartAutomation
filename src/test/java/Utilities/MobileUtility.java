package Utilities;

import Models.Mobile;

import java.util.Comparator;
import java.util.List;

public class MobileUtility {

    private static double extractPrice(String priceStr) {
        String cleaned = priceStr.replaceAll("[^0-9.]", "");
        if (cleaned.isEmpty()) {
            return 0;
        }
        return Double.parseDouble(cleaned);
    }

    // Lambda alternative: mobiles.sort((m1, m2) -> Double.compare(extractPrice(m1.getPrice()), extractPrice(m2.getPrice())));
    // Even shorter:       mobiles.sort(Comparator.comparingDouble(m -> extractPrice(m.getPrice())));
    public static List<Mobile> sortByPriceAscending(List<Mobile> mobiles) {
        mobiles.sort(new Comparator<Mobile>() {
            @Override
            public int compare(Mobile m1, Mobile m2) {
                double price1 = extractPrice(m1.getPrice());
                double price2 = extractPrice(m2.getPrice());
                return Double.compare(price1, price2);
            }
        });
        return mobiles;
    }

    // Lambda alternative: mobiles.sort((m1, m2) -> Double.compare(extractPrice(m2.getPrice()), extractPrice(m1.getPrice())));
    // Even shorter:       mobiles.sort(Comparator.comparingDouble(m -> extractPrice(m.getPrice())).reversed());
    public static List<Mobile> sortByPriceDescending(List<Mobile> mobiles) {
        mobiles.sort(new Comparator<Mobile>() {
            @Override
            public int compare(Mobile m1, Mobile m2) {
                double price1 = extractPrice(m1.getPrice());
                double price2 = extractPrice(m2.getPrice());
                return Double.compare(price2, price1);
            }
        });
        return mobiles;
    }
}
