package comp2850.banking

class StudentAccount(holder: String) : BankAccount(holder) {

    var overdraft: Int = 0
        set(value) {
            require(overdraft <= 100 && overdraft >= 0) { throw IllegalArgumentException("Overdraft limit must be in range 0 - 100") }
            field = value
        }

    
    fun withdrawalsAllowed(amount: Double): Boolean {
        if (balance - amount < -overdraft) {
            return false
        }
        else {
            return true
        }
    }

    override fun withdraw(amount: Int): Unit {
        require(amount > 0) { throw IllegalArgumentException("Withdrawal amount must be greater than 0") }
    
        if (withdrawalsAllowed(amount.toDouble()) == false) {
            throw IllegalArgumentException("Insufficient funds for withdrawal")
        }
        else {
            balance -= amount
        }
    }
    
    override fun toString(): String {
        return "Account for $holder, balance = $balance (overdraft = $overdraft)"
    }

}