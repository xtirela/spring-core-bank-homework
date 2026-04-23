package model;

public class Account
{
    private int id;
    private int userId;
    private int moneyAmount;


    public void setMoneyAmount(int moneyAmount)
    {
        this.moneyAmount = moneyAmount;
    }
    public int getMoneyAmount()
    {
        return moneyAmount;
    }

    public int getUserId()
    {
        return userId;
    }

    public int getId()
    {
        return id;
    }

    public Account(int id, int userId, int moneyAmount)
    {
        this.id = id;
        this.userId = userId;
        this.moneyAmount = moneyAmount;
    }

    @Override
    public String toString() {
        return "model.Account{" +
                "id=" + id +
                ", userId=" + userId +
                ", moneyAmount=" + moneyAmount +
                '}';
    }
}
