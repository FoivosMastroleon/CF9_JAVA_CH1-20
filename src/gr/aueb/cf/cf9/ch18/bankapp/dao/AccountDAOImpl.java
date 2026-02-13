package gr.aueb.cf.cf9.ch18.bankapp.dao;

import gr.aueb.cf.cf9.ch18.bankapp.model.Account;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static java.util.Locale.filter;

public class AccountDAOImpl  implements IAccountDAO{
    private final List<Account> accounts = new ArrayList<>();


    @Override
    public Account saveOrUpdate(Account account) {
        int index = accounts.indexOf(account);

        if (index == -1) {
            accounts.add(account);
            return  account;
        }

            accounts.set(index, account);
            return accounts.get(index);
    }

    @Override
    public void remove(String iban) {
        accounts.removeIf(account -> account.getIban().equals(iban));

    }

    @Override
    public Optional<Account> findByIban(String iban) {
        return accounts.stream()
        .filter(account -> account.getIban().equals(iban))
                .findFirst();
    }

    @Override
    public List<Account> GetAllAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    @Override
    public boolean isAccountExist(String iban) {
        return accounts.stream()
                .anyMatch(account -> account.getIban().equals(iban));
    }


    public long count() {
        return accounts.size();
    }
}
