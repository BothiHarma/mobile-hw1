package orders

/**
 * Returns a human-readable description of the order status.
 * Use a `when` expression on [order].status:
 *   - Created  -> "Order {id} is new"
 *   - Paid     -> "Order {id} is paid"
 *   - Cancelled -> "Order {id} is cancelled: {reason}"
 */
fun processOrder(order: Order): String {
    val status = order.status // Была введена для Cancelled
    return when (status){
        is OrderStatus.Created -> "Order ${order.id} is new"
        is OrderStatus.Paid -> "Order ${order.id} is paid"
        is OrderStatus.Cancelled -> "Order ${order.id} is cancelled: ${status.reason}"
    }
}
