package orders

/**
 * Applies a percentage discount to every product in the order.
 *
 * Hint: use [products] to read the current list, [removeProductById] and
 * [addProduct] to replace each product with a discounted copy.
 * Use [Product.copy] to create a new product with a modified price.
 *
 * @param discountPercent discount percentage (e.g. 10 means 10%)
 * @param logger optional callback invoked with a log message for each product
 */
fun Order.applyDiscount(
    discountPercent: Int,
    logger: ((String) -> Unit)? = null
) {
    val currentProducts = products // делаем копию чтобы не изменять список в процессе цикла

    // удаляем старые товары
    for (product in currentProducts) {
        removeProductById(product.id)
    }

    // добавляем товары со скидкой
    for (product in currentProducts) {
        val discountedPrice = product.price * (100 - discountPercent) / 100
        val discountedProduct = product.copy(price = discountedPrice)
        addProduct(discountedProduct)
        logger?.invoke("Discount ${discountPercent}% for ${product.name}: result ${discountedPrice}")
    }
}
