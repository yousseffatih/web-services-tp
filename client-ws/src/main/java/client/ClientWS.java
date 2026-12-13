package client;

import proxy.BankAccount;
import proxy.EBank;
import proxy.EBankServices;

import java.util.List;

public class ClientWS {
    public static void main(String[] args) {
        EBankServices middleware = new EBank().getEBankServicesPort();
        System.out.println(middleware.convertEuroToDh(50));

        BankAccount bankAccount = middleware.getAccount(1);

        System.out.println(bankAccount.getAccountId());

        System.out.println(bankAccount.getAmount());

        System.out.println(bankAccount.getCreatedAt());

        List<BankAccount> accounts = middleware.accountList();
        accounts.forEach( acc -> {
            System.out.println("--------------------------------");
            System.out.println(acc.getAccountId());

            System.out.println(acc.getAmount());

            System.out.println(acc.getCreatedAt());
        });


    }
}
