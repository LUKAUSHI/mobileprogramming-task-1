class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            println("withdrawing $amount$ + $transactionFee$ fee.")
            super.withdraw(totalAmount)
        } else {
            println("withdrawal failed: low funds including fee.")
        }
    }
}
