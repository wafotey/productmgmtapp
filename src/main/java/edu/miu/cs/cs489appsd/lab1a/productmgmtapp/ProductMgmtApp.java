package edu.miu.cs.cs489appsd.lab1a.productmgmtapp;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;

public class ProductMgmtApp {

    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {
        Product[] products = new Product[] {
                new Product(new BigInteger("31288741190182539912"), "Banana", LocalDate.parse("2025-01-24"), 124, new BigDecimal("0.55")),
                new Product(new BigInteger("29274582650152771644"), "Apple", LocalDate.parse("2024-12-09"), 18, new BigDecimal("1.09")),
                new Product(new BigInteger("91899274600128155167"), "Carrot", LocalDate.parse("2025-03-31"), 89, new BigDecimal("2.99")),
                new Product(new BigInteger("31288741190182539913"), "Banana", LocalDate.parse("2025-02-13"), 240, new BigDecimal("0.65"))
        };

        printProducts(products);
    }

    public static void printProducts(Product[] products) {
        // sort by name asc then unitPrice desc
        Comparator<Product> cmp = Comparator
                .comparing(Product::getName, Comparator.nullsLast(String::compareToIgnoreCase))
                .thenComparing(Product::getUnitPrice, Comparator.nullsLast(Comparator.reverseOrder()));
        Product[] sorted = Arrays.copyOf(products, products.length);
        Arrays.sort(sorted, cmp);

        // JSON
        System.out.println(toJson(sorted));

        // XML
        System.out.println(toXml(sorted));

        // CSV
        System.out.println(toCsv(sorted));
    }

        private static String toJson(Product[] products) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < products.length; i++) {
            Product p = products[i];
            sb.append("    { \"productId\":").append(p.getProductId())
              .append(", \"name\":\"").append(escape(p.getName())).append("\"")
                            .append(", \"dateSupplied\":\"").append(p.getDateSupplied() != null ? DF.format(p.getDateSupplied()) : "").append("\"")
              .append(", \"quantityInStock\":").append(p.getQuantityInStock())
              .append(", \"unitPrice\":").append(formatMoney(p.getUnitPrice()))
              .append(" }");
            if (i < products.length - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    private static String toXml(Product[] products) {
        StringBuilder sb = new StringBuilder();
        sb.append("<products>\n");
        for (Product p : products) {
            sb.append("  <product>\n");
            sb.append("    <productId>").append(p.getProductId()).append("</productId>\n");
            sb.append("    <name>").append(escapeXml(p.getName())).append("</name>\n");
                        sb.append("    <dateSupplied>").append(p.getDateSupplied() != null ? DF.format(p.getDateSupplied()) : "").append("</dateSupplied>\n");
            sb.append("    <quantityInStock>").append(p.getQuantityInStock()).append("</quantityInStock>\n");
            sb.append("    <unitPrice>").append(formatMoney(p.getUnitPrice())).append("</unitPrice>\n");
            sb.append("  </product>\n");
        }
        sb.append("</products>");
        return sb.toString();
    }

    private static String toCsv(Product[] products) {
        StringBuilder sb = new StringBuilder();
        sb.append("productId,name,dateSupplied,quantityInStock,unitPrice\n");
        for (Product p : products) {
            sb.append(p.getProductId()).append(",")
              .append(escapeCsv(p.getName())).append(",")
                            .append(p.getDateSupplied() != null ? DF.format(p.getDateSupplied()) : "").append(",")
              .append(p.getQuantityInStock()).append(",")
              .append(formatMoney(p.getUnitPrice()))
              .append("\n");
        }
        return sb.toString();
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static String escapeXml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    private static String escapeCsv(String s) {
        if (s == null) return "";
        boolean needsQuote = s.contains(",") || s.contains("\n") || s.contains("\"");
        String v = s.replace("\"", "\"\"");
        return needsQuote ? "\"" + v + "\"" : v;
    }

    private static String formatMoney(BigDecimal m) {
        if (m == null) return "0";
        return m.stripTrailingZeros().toPlainString();
    }
}
