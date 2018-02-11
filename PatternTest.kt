object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val orders: Orders = MemoryOrders()
        check(orders.find(1) == null)
        orders.save(Order(1, "first"))
        orders.save(Order(1, "updated"))
        check(orders.find(1) == Order(1, "updated"))
        println("Tests passed")
    }
}
