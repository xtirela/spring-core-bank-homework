package service;

import model.Account;
import model.User;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AccountService
{
    private final AccountProperties accountProperties;
    private final UserService userService;

    private Map<Integer, Account> accountMap;

    private int counter = 0;

    public AccountService(UserService userService, AccountProperties accountProperties)
    {
        this.userService = userService;
        this.accountProperties = accountProperties;
        accountMap = new HashMap<Integer, Account>();
    }

    public String createAccount(int userId)
    {
        User user = userService.getUserById(userId);
        if (user == null)
        {
            return "Error, user with id " + userId + " not found";
        }

        Account newAccount;
        counter++;

//        if (getUserAccounts(userId).isEmpty())
//        {
            newAccount = new Account(counter, userId, accountProperties.getDefaultAmount());
//        }
//        else
//        {
//            newAccount = new model.Account(counter, userId, 0);
//        }


        accountMap.put(counter, newAccount);
        user.getAccountList().add(newAccount);
        return newAccount.toString();
    }

    public String depositMoney(int accountId, int moneyAmount)
    {
        Account account = getAccountById(accountId);
        if (account == null)
        {
            return "Error, account with id " + accountId + " not found";
        }
        else
        {
            if (moneyAmount <= 0)
            {
                return "Error, money amount must be greater than 0";
            }

            account.setMoneyAmount(account.getMoneyAmount() + moneyAmount);
            return "Deposited " + moneyAmount + " to account " + accountId + " . New balance = " + account.getMoneyAmount();
        }
    }

    public String withdrawMoney(int accountId, int moneyAmount)
    {
        Account account = getAccountById(accountId);
        if (account == null)
        {
            return "Error, account with id " + accountId + " not found";
        }
        else
        {
            if (account.getMoneyAmount() >= moneyAmount)
            {
                if (moneyAmount <= 0)
                {
                    return "Error, money amount must be greater than 0";
                }
                account.setMoneyAmount(account.getMoneyAmount() - moneyAmount);
                return "Withdrew " + moneyAmount + "from account" + accountId + " . New balance: " + account.getMoneyAmount();
            }
            else
            {
                return "Error, insufficient funds on account with id = " + accountId + ", moneyAmount =" + account.getMoneyAmount() + ", attempted withdraw = " + moneyAmount;
            }
        }
    }

    public String closeAccount(int accountId)
    {
        Account account = getAccountById(accountId);
        if (account == null)
        {
            return "Error, account with id " + accountId + " not found";
        }
        else
        {
            List<Account> accountList = userService.getUserById(account.getUserId()).getAccountList();
            if (accountList.size() > 1)
            {
                int moneyToAdd = account.getMoneyAmount();
                accountMap.remove(accountId);
                userService.getUserById(account.getUserId()).getAccountList().remove(account);

                Account targetAccount = accountList.getFirst();

                targetAccount.setMoneyAmount(targetAccount.getMoneyAmount() + moneyToAdd);
                return "model.Account" + accountId + "closed. Remaining balance "+ moneyToAdd + " transferred to account " + targetAccount.getId();
            }
            else
            {
               return "Error, user with id "+ account.getUserId() + " has only one account left, cannot delete last account";
            }
        }
    }

    public String transferMoney(int sourceAccountId, int targetAccountId, int moneyAmount)
    {
        Account sourceAccount = getAccountById(sourceAccountId);
        if (sourceAccount == null)
        {
            return "Error, account with id " + sourceAccountId + " not found";
        }

        Account targetAccount = getAccountById(targetAccountId);
        if (targetAccount == null)
        {
            return "Error, account with id " + targetAccountId + " not found";
        }

        if (sourceAccount.getMoneyAmount() >= moneyAmount)
        {
            if (moneyAmount <= 0)
            {
                return "Error, money amount must be greater than 0";
            }
            if (sourceAccount.getUserId() != targetAccount.getUserId())
            {
                int sum_received = ((int) (moneyAmount * (1d-accountProperties.getTransferComission()))) ;

                targetAccount.setMoneyAmount(sum_received);
                sourceAccount.setMoneyAmount(sourceAccount.getMoneyAmount() - moneyAmount);

                return "Transfer completed from account " + sourceAccountId + " to account " + targetAccountId + ". Amount = " + moneyAmount + " received = " + sum_received + " comission = " + accountProperties.getTransferComission();
            }
            else
            {
                targetAccount.setMoneyAmount(targetAccount.getMoneyAmount() + moneyAmount);
                sourceAccount.setMoneyAmount(sourceAccount.getMoneyAmount() - moneyAmount);

                return "Transfer completed from account" + sourceAccountId + " to account " + targetAccountId + ". Amount: " + moneyAmount + "(no commission, same user)";
            }
        }
        else
        {
            return "Error, insufficient funds on account with id = " + sourceAccountId + ", moneyAmount =" + sourceAccount.getMoneyAmount() + ", attempted transfer = " + moneyAmount;
        }
    }

    public List<Account> getUserAccounts(int userId)
    {
        return userService.getUserById(userId).getAccountList();
    }

    public Map<Integer,Account> getAccountMap()
    {
        return accountMap;
    }

    public Account getAccountById(int accountId)
    {
        if (accountMap.containsKey(accountId))
        {
            return accountMap.get(accountId);
        }
        else
        {
            return null;
        }
    }
}
