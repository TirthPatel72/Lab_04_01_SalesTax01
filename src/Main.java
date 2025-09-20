//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
      double purchasePrise = 100.0;

      final double SALES_TAX_RATE = 0.05;

        double salesTax = purchasePrise * SALES_TAX_RATE;
        double totalPrise = purchasePrise + salesTax;

        System.out.println("Purchase Price: $" + purchasePrise);
        System.out.println("Sales Tax: $" + salesTax);
        System.out.println("Total Price: $" + totalPrise);
    }
}