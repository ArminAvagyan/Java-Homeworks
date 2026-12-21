public class CardTransaction implements Transaction {

    private CardAccount getCard(Account account) throws BankTransactionException {
        if (account == null || account.getClass() != CardAccount.class) {
            throw new BankTransactionException("This is not a card account.");
        }
        return (CardAccount) account;
    }

    private void checkActive(CardAccount card) throws BankTransactionException {
        if (card.getCardStatus() != CardStatus.ACTIVE) {
            throw new BankTransactionException("The card is not active.");
        }
    }

    private void checkAmount(double amount) throws BankTransactionException {
        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive.");
        }
    }

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        CardAccount card = getCard(account);
        checkActive(card);
        checkAmount(amount);
        card.setBalance(card.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        CardAccount card = getCard(account);
        checkActive(card);
        checkAmount(amount);

        if (card.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on the card.");
        }

        card.setBalance(card.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        CardAccount from = getCard(fromAccount);
        CardAccount to = getCard(toAccount);
        checkActive(from);
        checkActive(to);
        checkAmount(amount);

        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on the source card.");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        return getCard(account).getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        cardAccount.setCardStatus(CardStatus.BLOCKED);
    }
}
