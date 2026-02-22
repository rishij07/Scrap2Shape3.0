package com.example.scrap2shape.wallet

object WalletManager {

    private var balance = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun addMoney(amount: Double) {
        balance += amount
    }

    fun reset() {
        balance = 0.0
    }
}