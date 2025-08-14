package com.exemple.backendebanking;

import com.exemple.backendebanking.entities.AccountOperation;
import com.exemple.backendebanking.entities.CurrentAccount;
import com.exemple.backendebanking.entities.Customer;
import com.exemple.backendebanking.entities.SavingAccount;
import com.exemple.backendebanking.enums.AccountStatus;
import com.exemple.backendebanking.enums.OperationType;
import com.exemple.backendebanking.repositories.AccountOperationRepository;
import com.exemple.backendebanking.repositories.BankAccountRepository;
import com.exemple.backendebanking.repositories.CustomerRepository;
import com.exemple.backendebanking.services.BankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class BackendEbankingApplication {

    public static void main(String[] args) {

        SpringApplication.run(BackendEbankingApplication.class, args);
    }

   @Bean
   CommandLineRunner commandLineRunner(BankService bankService) {
        return args -> {
            bankService.consulter();
        };
   }
   @Bean
     CommandLineRunner start(CustomerRepository customerRepository, BankAccountRepository bankAccountRepository, AccountOperationRepository accountOperationRepository) {
        return args -> {
            Stream.of("Hassan","Yassine","Aicha").forEach(name -> {
                Customer customer = new Customer();
                customer.setName(name);
                customer.setEmail(name+"@gmail.com");
                customerRepository.save(customer);
            });
            customerRepository.findAll().forEach(cust ->{
                CurrentAccount currentAccount = new CurrentAccount();
                currentAccount.setId(UUID.randomUUID().toString());
                currentAccount.setBalance(Math.random()*9000);
                currentAccount.setCreatedAt(new Date());
                currentAccount.setStatus(AccountStatus.CREATED);
                currentAccount.setCustomer(cust);
                currentAccount.setOverdraft(9000);
                bankAccountRepository.save(currentAccount);

                SavingAccount savingAccount = new SavingAccount();
                savingAccount.setId(UUID.randomUUID().toString());
                savingAccount.setBalance(Math.random()*9000);
                savingAccount.setCreatedAt(new Date());
                savingAccount.setStatus(AccountStatus.CREATED);
                savingAccount.setCustomer(cust);
                savingAccount.setInterestRate(5.5);
                bankAccountRepository.save(savingAccount);
            });
            bankAccountRepository.findAll().forEach(acc ->{
                for (int i =0; i<10 ;i++){
                    AccountOperation accountOperation = new AccountOperation();
                    accountOperation.setOperationDate(new Date());
                    accountOperation.setAmount(Math.random()*12000);
                    accountOperation.setType(Math.random()>0.5? OperationType.CREDIT: OperationType.DEBIT);
                    accountOperation.setBankAccount(acc);
                    accountOperationRepository.save(accountOperation);
                }
            });
        };
   }
}
