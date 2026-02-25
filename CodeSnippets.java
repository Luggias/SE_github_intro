
// Exercise 1 - Step 3a
public record Amount(long amountInCents, Currency currency) {

    public Amount {
        if (currency == null) {throw new IllegalArgumentException("Currency cannot be null");}
    }

    public static Amount of(double amount, Currency currency) {
        return ofCents(Math.round(amount * 100), currency);
    }

    public static Amount ofCents(long amountInCents, Currency currency) {
        return new Amount(amountInCents, currency);
    }
    
    public double amount() {
        return amountInCents / 100d;
    }
    
    @Override
    public String toString() {
        return currency() + " " + amount();
    }

}

// Exercise 2 Alex Issue A ChfAccount Class, Part 1

public class ChfAccount {

    String name;
    Double balance;
    public ChfAccount(String name) {
        this.name = name;
        this.balance = 0.0;
    }

    public Double getBalance() {
        return this.balance;
    }

    public String toString() {
        return this.name + " has " + this.balance;
    }

}

// Exercise 2 Alex Issue A ChfAccountTest Class, Part 2

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChfAccountTest {

    @Test
    void simpleTest() {
        ChfAccount alexAccount = new ChfAccount("Alex");

        Double actualBalance = alexAccount.getBalance();

        assertEquals(0.0, actualBalance);

    }

}

// Exercise 2 Ben Issue B AmountTest

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AmountTest {

    @Test
    void amountConversionTest() {
        Amount oneHundredUSD = Amount.of(100.0, Currency.USD);
        double amount = oneHundredUSD.amount();

        assertEquals(100.0, amount);
    }
}

// Exercise 3 Alex - Part 1
public class ChfAccount {

    String name;
    Double balance;
    public ChfAccount(String name) {
        this.name = name;
        this.balance = 0.0;
    }

    public void deposit(Amount amount) {
        if (amount.currency() != Currency.CHF) {throw new RuntimeException();}

        this.balance += amount.amount();

    }

    public Amount getBalance() {
        return Amount.of(this.balance, Currency.CHF);
    }

    public String toString() {
        return this.name + " has " + this.balance;
    }

}

// Exercise 3 Alex - Part 2

public enum Currency {
    EUR, GBP, USD, CHF
}

// Exercise 3 Alex - Part 3

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ChfAccountTest {

    @Test
    void depositTest() {
        ChfAccount aliceAccount = new ChfAccount("Alex");
        Amount oneHundredCHF = Amount.of(100, Currency.CHF);

        aliceAccount.deposit(oneHundredCHF);
        Amount actualBalance = aliceAccount.getBalance();

        assertEquals(actualBalance, oneHundredCHF);

    }

    @Test
    void currencyMismatchTest() {
        ChfAccount aliceAccount = new ChfAccount("Alex");
        Amount oneHundredUSD = Amount.of(100, Currency.USD);

        assertThrows(Exception.class, () -> {
            aliceAccount.deposit(oneHundredUSD);});

    }

}

// Exercise 3 - Ben - Part 1: Replacement in Amount.java

    public long amount() {return amountInCents; }


// Exercise 3 - Ben - Part 2: Replacement in AmountTest.java

public class AmountTest {

    @Test
    void amountConversionTest() {
        Amount oneHundredCHF = Amount.of(100.0, Currency.CHF);
        double amount = oneHundredCHF.amount();

        assertEquals(10000.0, amount);
    }
}

// Exercise 3 - Ben - Part 3:

public enum Currency {
    CHF, EUR, GBP, USD
}

// Post - Exercise Analysis - Part 1

public class AmountAdder {

    public static Amount add(Amount a1, Amount a2) {
        assert a1.currency() == a2.currency();
        Amount result = new Amount(a1.amount() + a2.amount(), a1.currency());
        return result;
    }
}

// Post - Exercise Analysis - Part 2 : Replace

        this.balance = AmountAdder.add(amount,getBalance()).amount();
