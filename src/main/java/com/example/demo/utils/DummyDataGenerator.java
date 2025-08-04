package com.example.demo.utils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.example.demo.Entity.Transaction;
public class DummyDataGenerator {
private static final String AlpALPHANUMERIC_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
private static final int TRANSACTION_ID_LENGTH = 8;
private static final Random RANDOM=new Random();
	public static List<Transaction> generateDummyTransactions(int transactionCount, String companyName,
			String branchName) {
List<Transaction> transaction=new ArrayList<>();
for(int i=0;i<transactionCount;i++) {
	transaction.add(new Transaction(generateTransactionId(), LocalDate.now(), Math.random()*1000, "Transaction From "+branchName+" branch", companyName));
}
		return transaction;
	}
	public static String generateTransactionId() {
		StringBuilder transactionId=new StringBuilder(TRANSACTION_ID_LENGTH);
		for(int i=0;i<TRANSACTION_ID_LENGTH;i++) {
			transactionId.append(AlpALPHANUMERIC_CHARACTERS.charAt(RANDOM.nextInt(AlpALPHANUMERIC_CHARACTERS.length())));
		}
		return transactionId.toString();
	}

}
