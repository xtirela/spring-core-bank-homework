package console;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import service.AccountService;
import service.UserService;

import java.util.Scanner;

@Component
public class ConsoleListener
{
    UserService userService;
    AccountService accountService;

    public ConsoleListener(UserService userService, AccountService accountService)
    {
        this.userService = userService;
        this.accountService = accountService;
    }

    void Start()
    {
        Scanner scanner = new Scanner(System.in);
        String command = "";

        while (!command.equals("EXIT"))
        {
            System.out.println("\nEnter command:");
            command = scanner.nextLine();
            commandController(command,scanner);
        }
        scanner.close();
    }

    void commandController(String command,Scanner scanner)
    {
        int accountId = 0;
        int accountIdTarget = 0;
        switch (command)
        {
            case "USER_CREATE":

                System.out.println("\nEnter login:");

                System.out.println(userService.createUser(scanner.nextLine()));
                break;

            case "SHOW_ALL_USERS":
                System.out.println(userService.getUserMap());
                break;

            case "ACCOUNT_CREATE":
                System.out.println("\nEnter user id:");

                System.out.println(accountService.createAccount(scanner.nextInt()));
                scanner.nextLine();
                break;

            case "ACCOUNT_DEPOSIT":
                System.out.println("\nEnter account id:");
                accountId = scanner.nextInt();
                System.out.println("\nEnter amount:");

                System.out.println(accountService.depositMoney(accountId,scanner.nextInt()));
                scanner.nextLine();
                break;

            case "ACCOUNT_WITHDRAW":
                System.out.println("\nEnter account id:");
                accountId = scanner.nextInt();
                System.out.println("\nEnter amount:");

                System.out.println(accountService.withdrawMoney(accountId,scanner.nextInt()));
                scanner.nextLine();
                break;

            case "ACCOUNT_TRANSFER":

                System.out.println("\nEnter source account id:");
                accountId = scanner.nextInt();

                System.out.println("\nEnter target account id:");
                accountIdTarget = scanner.nextInt();

                System.out.println("\nEnter amount:");

                System.out.println(accountService.transferMoney(accountId,accountIdTarget,scanner.nextInt()));
                scanner.nextLine();
                break;

            case "ACCOUNT_CLOSE":

                System.out.println("\nEnter account id to close:");

                System.out.println(accountService.closeAccount(scanner.nextInt()));
                scanner.nextLine();
                break;

            case "EXIT":

                scanner.close();
                System.out.println("MiniBank stopped");
                System.exit(0);
                break;
        }
    }


    @PostConstruct
    void PrintStartMessage()
    {
        System.out.println("MiniBank started. Type EXIT to stop.\n" +
                "Available commands: USER_CREATE, SHOW_ALL_USERS, ACCOUNT_CREATE,\n" +
                "ACCOUNT_DEPOSIT, ACCOUNT_WITHDRAW, ACCOUNT_TRANSFER, ACCOUNT_CLOSE, EXIT");
        Start();
    }

}
