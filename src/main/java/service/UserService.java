package service;

import model.User;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class UserService
{

    private Map<Integer, User> userMap;

    private int counter = 0;

    private final AccountService accountService;

    public UserService(@Lazy AccountService accountService)
    {
        userMap = new HashMap<Integer, User>();
        this.accountService = accountService;
    }

    @Override
    public String toString()
    {
        return "service.UserService{" +
                "userMap=" + userMap +
                '}';
    }

    public String createUser(String login)
    {
        if (isLoginFree(login))
        {
            counter++;

            User newUser = new User(counter, login);
            userMap.put(counter, newUser);

            accountService.createAccount(counter);

            return "model.User created: " + newUser;

        }
        else
        {
            return "Error, login " + login + " is already taken";
        }
    }


    public Map<Integer,User> getUserMap()
    {
        return userMap;
    }

    public User getUserById(int userId)
    {
        return userMap.get(userId);
    }

    public boolean isLoginFree(String login)
    {
        for(User user : userMap.values())
        {
            if(user.getLogin().equals(login))
            {
                return false;
            }
        }
        return true;
    }
}
