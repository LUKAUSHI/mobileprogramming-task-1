open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("deposited $amount$ into account $accountNumber. new balance: $balance$")
        } else {
            println("deposit failed: amount must be positive.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("withdrew $amount$ from account $accountNumber. New balance: $balance$")
        } else {
            println("withdrawal failed: insufficient funds or invalid amount.")
        }
    }

    fun printInfo() {
        println("account Number: $accountNumber")
        println("owner: $ownerName")
        println("balance: $balance$")
        println("----------------------------")
    }
}
