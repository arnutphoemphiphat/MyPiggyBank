package ` com`.learning

class PiggyBank(val ownerName: String) {
    var money: Double = 0.0

    fun addMoney(amount: Double) {
        money += amount
        println("หยอดเงินใส่กระปุกของ $ownerName จำนวน $amount บาท")
    }

    fun showMoney() {
        println("กระปุกของ $ownerName มีเงินทั้งหมด $money บาท")
    }
}