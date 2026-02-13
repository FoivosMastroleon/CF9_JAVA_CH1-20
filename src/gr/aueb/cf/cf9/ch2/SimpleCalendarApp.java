package gr.aueb.cf.cf9.ch2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class SimpleCalendarApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy HH:mm:ss", new Locale("el", "GR"));

        Map<LocalDate, String> events = new java.util.HashMap<>();
        while (true) {

            System.out.println("\n --- Ημερολογιο ---");
            System.out.println("\n1. Προσθήκη γεγονότος");
            System.out.println("\n2. Προσθήκη γεγονότων");
            System.out.println("\n3. Έξοδος");
            System.out.println("\n4. Επιλογή");

            String choice = scanner.nextLine();

            switch (choice) {
                case  "1":
                    System.out.println("22/10/2025");
                    String dateInput = scanner.nextLine();

                    try {
                        LocalDate date= LocalDate.parse(dateInput, formatter);

                        System.out.println("Γεννέθλια Σπυράκου");
                        String event = scanner.nextLine();

                        events.put(date, event);

                        System.out.println("Το γεγονός αποθηκεύτηκε επιτυχώς!");

                    } catch (Exception e) {
                        System.out.println(" Απέτυχες.");
                    }
                    break;

                case "2":
                    if (events.isEmpty()) {
                        System.out.println("Δεν έχει");
                    } else {
                        System.out.println("Καταγεγραμμένα γεγονότα:");
                        events.entrySet().stream()
                                .sorted(Map.Entry.comparingByKey())
                                .forEach(entry ->
                                        System.out.println(entry.getKey().format(formatter)
                                                + " -> " + entry.getValue()));
                    }
                    break;

                case "3":
                    System.out.println("έξοδος απο το ημερολόγιο. Φιλιά στον Σπύρο");
                    return;

                default:
                    System.out.println("ΛΕΦΤΑ ΕΧΕΙΣ ΠΕΣ");


            }


        }
    }

}
