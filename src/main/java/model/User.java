package model;

import java.util.ArrayList;
import java.util.List;

public class User
{
    private int id;
    private String login;

    public List<Account> getAccountList()
    {
        return accountList;
    }

    private List<Account> accountList;

    public User(int id,String login)
    {
        this.id = id;
        this.login = login;
        accountList = new ArrayList<>();
    }

    public String getLogin()
    {
        return login;
    }

    @Override
    public String toString() {
        return "model.User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountList=" + accountList +
                '}';
    }

}
