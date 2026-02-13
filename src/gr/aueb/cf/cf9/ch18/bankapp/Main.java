package gr.aueb.cf.cf9.ch18.bankapp;

import gr.aueb.cf.cf9.ch18.bankapp.controller.AccountController;
import gr.aueb.cf.cf9.ch18.bankapp.core.exceptions.InsufficientBalanceException;
import gr.aueb.cf.cf9.ch18.bankapp.core.exceptions.ValidationException;
import gr.aueb.cf.cf9.ch18.bankapp.dao.AccountDAOImpl;
import gr.aueb.cf.cf9.ch18.bankapp.dao.IAccountDAO;
import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountReadOnlyDTO;
import gr.aueb.cf.cf9.ch18.bankapp.service.AccountServiceImpl;

import javax.security.auth.login.AccountNotFoundException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import static gr.aueb.cf.cf9.ch5.CalculatorApp.printMenu;

public class Main {

    private final static IAccountDAO accountDAO = new AccountDAOImpl();
    private final static AccountServiceImpl accountService = new AccountServiceImpl(accountDAO);
    private final static AccountController accountController = new AccountController(accountService);
    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String option;
        String iban;

        while (true) {
            printMenu();
            option = scanner.nextLine();

            try {
                switch (option) {
                    case "1" -> {
                        System.out.println("Please insert iban");
                        iban = scanner.nextLine().trim();

                        System.out.println("Please insert balance");
                        BigDecimal balance = new BigDecimal(scanner.nextLine().trim());

                        AccountReadOnlyDTO readOnlyDTO = accountController.createNewAccount(iban, balance);
                        System.out.println("Account has been successfully created with iban: " +
                                readOnlyDTO.iban() + " balance: " + readOnlyDTO.balance());

                    }
                    case "2" -> {
                        System.out.println("Please insert iban");
                        iban = scanner.nextLine().trim();

                        System.out.println("Please insert amount to deposit");
                        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

                        accountController.deposit(iban, amount);
                        System.out.println("Successful deposit: " + amount + " Total amount: " + accountController.getBalance(iban));

                    }
                    case "3" -> {
                        System.out.println("Please insert iban");
                        iban = scanner.nextLine().trim();
                        System.out.println("Please insert amount to withdraw");
                        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

                        accountController.withdraw(iban, amount);
                        System.out.println("Successful withdrawal: " + amount + " Total amount: " + accountController.getBalance(iban));


                    }

                    case "4" -> {
                        System.out.println("Please insert iban");
                        iban = scanner.nextLine().trim();

                        BigDecimal balance = accountController.getBalance(iban);
                        System.out.println("Balance" + balance);

                    }

                    case "5" -> {
                        List<AccountReadOnlyDTO> readOnlyDTOS = accountController.getAllAccounts();

                        if (readOnlyDTOS.isEmpty()) {
                            System.out.println("No accounts found!");

                        } else {
                            readOnlyDTOS.forEach(System.out::println);
                        }
                    }

                    case "6" -> {
                        System.out.println("Exit....");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("Invalid option");

                }
            } catch (AccountNotFoundException e) {
                System.out.println("Account not found");

            } catch (NumberFormatException e) {
                System.out.println("Invalid number format");

            } catch (ValidationException e) {
                System.out.println("Invalid input" + e.getMessage());
            } catch (InsufficientBalanceException e) {
                System.out.println("Insufficient balance" + e.getMessage());
            } catch (gr.aueb.cf.cf9.ch18.bankapp.core.exceptions.AccountNotFoundException e) {
                throw new RuntimeException(e);
            }

        }
    }

    private static void printMenu() {
        System.out.println("=== Bank App ===" );
        System.out.println("1. Create new account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Get balance");
        System.out.println("5. Get all accounts");
        System.out.println("6. Exit");

    }
}