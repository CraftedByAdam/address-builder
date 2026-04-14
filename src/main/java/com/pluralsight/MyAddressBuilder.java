package com.pluralsight;

import java.util.Scanner;

public class MyAddressBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Provide the following information");

        System.out.print("Full Name: ");
        String fullName = scanner.nextLine();

        System.out.println();//for the space between the inputs

        System.out.print("Billing Street: ");
        String billingStreet = scanner.nextLine();

        System.out.print("Billing City: ");
        String billingCity = scanner.nextLine();

        System.out.print("Billing State: ");
        String billingState = scanner.nextLine();

        System.out.print("Billing Zip Code: ");
        String billingZipCode = scanner.nextLine();

        System.out.println();

        System.out.print("Shipping Street: ");
        String shippingStreet = scanner.nextLine();

        System.out.print("Shipping City: ");
        String shippingCity = scanner.nextLine();

        System.out.print("Shipping State: ");
        String shippingState = scanner.nextLine();

        System.out.print("Shipping Zip: ");
        String shippingZip = scanner.nextLine();

        System.out.println();

        StringBuilder information = new StringBuilder();
        information.append(fullName).append("\n\n");

        information.append("Billing Address:").append("\n");
        information.append(billingStreet).append("\n");
        information.append(billingCity).append(", ").append(billingState).append(" ").append(billingZipCode).append("\n\n");

//        information.append(billingState).append("\n");
//        information.append(billingZipCode).append("\n");

        information.append("Shipping Address:").append("\n");
        information.append(shippingStreet).append("\n");
        information.append(shippingCity).append(", ").append(" ").append(shippingState).append(" ").append(shippingZip);
//        information.append(shippingState).append("\n");
//        information.append(shippingZip).append("\n");

        System.out.println(information.toString());


        scanner.close();
    }
}
