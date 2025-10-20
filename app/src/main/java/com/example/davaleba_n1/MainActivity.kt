package com.example.davaleba_n1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

}


//ნაწილი 1
open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    var balance: Double = 0.0;

    fun getBalance() {
        println(balance);
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance + 1;
            println("ბალანსი გაიზარდა")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance - 1;
            println("ბალანსი შემცირდა")
        } else {
            println("ოპერაცია ვერ შესრულდა!")
        }
    }

    fun printInfo() {
        println("ანგარიშის ნომერი: $accountNumber")
        println("მფლობელი: $ownerName")
        println("ბალანსი: $balance")
    }

}

//ნაწილი 2
class SavingsAccount(
    accountNumber: String,
    ownerName: String,

    ) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("თანხის გამოტანა შეუძლებელია!")
        } else {

            super.withdraw(amount)
        }
    }

}

class VIPAccount(
    accountNumber: String,
    ownerName: String,

    ) : Account(accountNumber, ownerName) {
    var transactionFee: Double = 2.0
    override fun withdraw(amount: Double) {
        var totalAmount = amount + transactionFee
        if (balance >= totalAmount) {
            totalAmount - 1
        } else {
            println("ოპერაცია ვერ შესრულდა.")
        }
    }

}

fun main() {
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}



