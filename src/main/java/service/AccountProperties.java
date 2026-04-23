package service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AccountProperties
{
    @Value("${account.default-amount}")
    private int defaultAmount;

    @Value("${account.transfer-commission}")
    private double transferComission;

    public int getDefaultAmount()
    {
        return defaultAmount;
    }

    public double getTransferComission()
    {
        return transferComission;
    }
}
