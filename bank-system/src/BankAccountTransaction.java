public class BankAccountTransaction implements Transaction {

    private BankAccount getBankAccount(Account account) throws BankTransactionException {
        if (account == null || account.getClass() != BankAccount.class) {
            throw new BankTransactionException("This is not a bank account.");
        }
        return (BankAccount) account;
    }

    private void checkAmount(double amount) throws BankTransactionException {
        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive.");
        }
    }

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        BankAccount bankAccount = getBankAccount(account);
        checkAmount(amount);

        if (bankAccount.getBankAccountType() != BankAccountType.DEBIT) {
            throw new BankTransactionException("Deposit is allowed only for debit accounts.");
        }

        bankAccount.setBalance(bankAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        BankAccount bankAccount = getBankAccount(account);
        checkAmount(amount);

        if (bankAccount.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Withdraw is allowed only for credit accounts.");
        }
        if (bankAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money in the bank account.");
        }

        bankAccount.setBalance(bankAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        BankAccount from = getBankAccount(fromAccount);
        BankAccount to = getBankAccount(toAccount);
        checkAmount(amount);

        if (from.getBankAccountType() != BankAccountType.DEBIT
                || to.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Transfer must be from a debit account to a credit account.");
        }
        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money in the source account.");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        return getBankAccount(account).getBalance();
    }
}
