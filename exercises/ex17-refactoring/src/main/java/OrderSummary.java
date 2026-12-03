import java.util.Locale;

/**
 * Exercise (Chapter 13: Refactoring Techniques) — cleaning up a long method.
 *
 * <p>{@link #summarize(String, String[], double[])} was once one long method. It
 * has been refactored, without changing what it does, using these techniques:
 *
 * <ul>
 *   <li><em>Extract Method</em> (13.2) — totalling, counting premium items,
 *       computing the discount, and formatting the report (and each item line)
 *       each live in their own method.
 *   <li><em>Split Loop</em> (13.5) — the loop that totalled prices and counted
 *       premium items is now two loops, each doing one thing.
 *   <li><em>Slide Statements</em> (13.6) — variables are declared next to their
 *       first use.
 *   <li><em>Replace magic numbers with named constants</em> — the tax rate,
 *       discount threshold, discount rate and premium price are named constants.
 * </ul>
 *
 * <p>{@code OrderSummaryTest} pins down the exact output, so the behaviour is
 * unchanged.
 *
 * <p>Relevant reading: 13.2 Extract Method, 13.5 Split Loop, 13.6 Slide
 * Statements.
 */
public class OrderSummary {

  private static final double TAX_RATE = 0.13;
  private static final double DISCOUNT_THRESHOLD = 200.0;
  private static final double DISCOUNT_RATE = 0.10;
  private static final double PREMIUM_PRICE = 100.0;

  /**
   * Builds a human-readable, multi-line summary of an order.
   *
   * <p>An order gets a 10% discount when its subtotal is more than $200, and tax
   * is then charged on the discounted amount. An item costing $100 or more counts
   * as a "premium" item.
   *
   * @param customer the customer's name
   * @param itemNames the name of each item, in order
   * @param itemPrices the price of each item, in the same order as {@code itemNames}
   * @return the formatted summary, with lines separated by {@code \n}
   */
  public static String summarize(String customer, String[] itemNames, double[] itemPrices) {
    double subtotal = calculateSubtotal(itemPrices);
    int premiumCount = countPremiumItems(itemPrices);
    double discount = calculateDiscount(subtotal);
    double taxable = subtotal - discount;
    double tax = taxable * TAX_RATE;
    double total = taxable + tax;
    return formatReport(
        customer, itemNames, itemPrices, premiumCount, subtotal, discount, tax, total);
  }

  private static double calculateSubtotal(double[] itemPrices) {
    double subtotal = 0.0;
    for (int i = 0; i < itemPrices.length; i++) {
      subtotal += itemPrices[i];
    }
    return subtotal;
  }

  private static int countPremiumItems(double[] itemPrices) {
    int premiumCount = 0;
    for (int i = 0; i < itemPrices.length; i++) {
      if (itemPrices[i] >= PREMIUM_PRICE) {
        premiumCount++;
      }
    }
    return premiumCount;
  }

  private static double calculateDiscount(double subtotal) {
    double discount = 0.0;
    if (subtotal > DISCOUNT_THRESHOLD) {
      discount = subtotal * DISCOUNT_RATE;
    }
    return discount;
  }

  private static String formatReport(
      String customer,
      String[] itemNames,
      double[] itemPrices,
      int premiumCount,
      double subtotal,
      double discount,
      double tax,
      double total) {
    StringBuilder report = new StringBuilder();
    report.append("Order summary for ").append(customer).append("\n");
    report.append("----------------------\n");
    for (int i = 0; i < itemNames.length; i++) {
      report.append(formatItemLine(itemNames[i], itemPrices[i]));
    }
    report.append(String.format(Locale.US, "Items: %d\n", itemNames.length));
    report.append(String.format(Locale.US, "Premium items: %d\n", premiumCount));
    report.append(String.format(Locale.US, "Subtotal: $%.2f\n", subtotal));
    report.append(String.format(Locale.US, "Discount: $%.2f\n", discount));
    report.append(String.format(Locale.US, "Tax: $%.2f\n", tax));
    report.append(String.format(Locale.US, "Total: $%.2f", total));
    return report.toString();
  }

  private static String formatItemLine(String name, double price) {
    return String.format(Locale.US, "%s: $%.2f\n", name, price);
  }
}
