package gr.aueb.cf.cf9.ch18.bankapp.service;

import gr.aueb.cf.cf9.ch18.bankapp.core.exceptions.InsufficientBalanceException;
import gr.aueb.cf.cf9.ch18.bankapp.core.mapper.Mapper;
import gr.aueb.cf.cf9.ch18.bankapp.dao.IAccountDAO;
import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountDepositDTO;
import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountInsertDTO;
import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountReadOnlyDTO;
import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountWithdrawalDTO;
import gr.aueb.cf.cf9.ch18.bankapp.model.Account;

import javax.security.auth.login.AccountNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;



public class AccountServiceImpl implements IAccountService {
    private final IAccountDAO accountDAO;
    
    public AccountServiceImpl(IAccountDAO accountDAO) {
        this.accountDAO = accountDAO;
    }

    @Override
    public AccountReadOnlyDTO createNewAccount(AccountInsertDTO insertDTO) {
        Account account = Mapper.mapToModelEntity(insertDTO);
        account = accountDAO.saveOrUpdate(account);
        return Mapper.mapToReadOnlyDTO(account);
    }

    @Override
    public void deposit(AccountDepositDTO depositDTO) throws AccountNotFoundException {

            Account account = accountDAO.findByIban(depositDTO.iban())
                    .orElseThrow(() -> new AccountNotFoundException("Account with iban " + depositDTO.iban() + " not found"));

            account.setBalance(account.getBalance().add(depositDTO.amount()));
            accountDAO.saveOrUpdate(account);

    }

    @Override
    public void withdraw(AccountWithdrawalDTO withdrawalDTO) throws InsufficientBalanceException, AccountNotFoundException {

       try {
        Account account = accountDAO.findByIban(withdrawalDTO.iban())
                .orElseThrow(() -> new AccountNotFoundException("Account with iban " + withdrawalDTO.iban() + " not found"));
        account.setBalance(account.getBalance());
        
        if (account.getBalance().compareTo(withdrawalDTO.amount()) < 0) {
            throw new InsufficientBalanceException("Invalid amount "+ withdrawalDTO.amount() +"for account with iban:  " + withdrawalDTO.iban() + "was greater than the balance!");
        }
        
        account.setBalance(account.getBalance().subtract(withdrawalDTO.amount()));
        accountDAO.saveOrUpdate(account);
    } catch ( AccountNotFoundException e) {
           System.err.printf("%s. The account with iban =%s was not found!\n", LocalDateTime.now(), withdrawalDTO.iban());
           throw e;
       } catch (InsufficientBalanceException e) {
           System.err.printf("%s. The amount=%f is greater than the balance of the account with iban=%s!\n",
                   LocalDateTime.now(), withdrawalDTO.amount(), withdrawalDTO.iban());
           throw e;
       }

       }

    @Override
    public BigDecimal getBalance(String iban) throws AccountNotFoundException {
        try {
            Account account = accountDAO.findByIban(iban)
                    .orElseThrow(() -> new AccountNotFoundException("Account with iban " + iban + " not found"));
            return account.getBalance();
        }catch (AccountNotFoundException e) {
            System.err.printf("%s. The account with the iban=%s was not found!\n", LocalDateTime.now(), iban);
            throw e;
        }
    }

    @Override
    public List<AccountReadOnlyDTO> getAllAccounts() {
        return accountDAO.GetAllAccounts().stream()
                .map(Mapper::mapToReadOnlyDTO)
                .collect(Collectors.toList());
    }
}
