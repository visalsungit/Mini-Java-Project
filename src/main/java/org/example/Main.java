package org.example;
import java.util.Scanner;
import java.lang.Math;
import java.util.Locale;
import java.text.NumberFormat;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static double calculateLoanMortgage(
            double principal,
            float annual_rate,
            byte term){
        final byte percentage = 100;
        final byte number_of_month_in_year = 12;
        // monthly_rate_caculation
        float monthly_rate = (annual_rate / percentage) * number_of_month_in_year;

        // number of payment month
        int number_of_month = term * number_of_month_in_year;

        //compounding power
        double compounding_power = Math.pow(1 + monthly_rate, number_of_month);
        double nominator = principal * monthly_rate * compounding_power;
        double denominator = compounding_power - 1;

        //mortgage calculation
        return nominator/denominator;
    }
    public static void main(String[] args) {
        Scanner InputScanner = new Scanner(System.in);
        System.out.print("Enter principal: ");
        double principal = InputScanner.nextDouble();

        System.out.print("Enter annual rate: ");
        float annual_rate = InputScanner.nextByte();

        System.out.print("Enter term(year): ");
        byte term = InputScanner.nextByte();

        double payment = Math.round(calculateLoanMortgage(principal, annual_rate, term));
        NumberFormat usCurrencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);
        String formattedAmountUS = usCurrencyFormatter.format(payment);
        System.out.println("Amount mortgage is: " + formattedAmountUS);
    }
}