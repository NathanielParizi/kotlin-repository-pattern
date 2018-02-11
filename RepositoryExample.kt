data class Order(val id: Int, val item: String)

interface Orders {
    fun save(order: Order)
    fun find(id: Int): Order?
}

class MemoryOrders : Orders {
    private val records = mutableMapOf<Int, Order>()
    override fun save(order: Order) { records[order.id] = order }
    override fun find(id: Int) = records[id]
}

fun main() {
    val orders: Orders = MemoryOrders()
    orders.save(Order(1, "book"))
    println(orders.find(1)?.item)
}
