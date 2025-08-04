package ejeep.card;

public class EJeepneyCard {
    private String cardNumber;
    private String cardHolderName;
    private double balance;

    // card number, name, and make the balance starts with 0.0
    public EJeepneyCard(String cardNumber, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.balance = 0.0;
    }

    // Load money to the card
    public void loadMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Loaded Php " + amount + ". New balance: Php " + balance);
        } else {
            System.out.println("Invalid amount. Please enter a positive value.");
        }
    }

    // Tap to pay 
    public boolean tap(double fare) {
        if (balance >= fare) {
            balance -= fare;
            System.out.println("Fare Php " + fare + " deducted. Remaining balance: Php " + balance);
            return true;
        } else {
            System.out.println("Insufficient balance!");
            return false;
        }
    }

    // Check balance
    public double checkBalance() {
        return balance;
    }

    // Get card number
    public String getCardNumber() {
        return cardNumber;
    }

    // Get the name of the card
    public String getCardHolderName() {
        return cardHolderName;
    }

    // presentation of card details

    public String toString() {
        return "Card [" + cardNumber + "], Name: " + cardHolderName + ", Balance: Php " + balance;
    }
}
