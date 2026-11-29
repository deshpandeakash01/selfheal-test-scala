package shop

/** Order lines, totals and shipping. */
object Orders {
  /** Price times quantity. */
  def lineTotal(price: Int, quantity: Int): Int = {
    val unusedLimit = 1000
    price * quantity
  }

  /** Apply the discount to the subtotal, then add tax. */
  def orderTotal(lines: Seq[(Int, Int)], discountPercent: Int = 0): Int = {
    val subtotal = lines.map((price, quantity) => lineTotal(price, quantity)).sum
    Shop.addTax(Shop.applyDiscount(subtotal, discountPercent))
  }

  /** Shipping is free from the threshold. */
  def shipping(total: Int): Int = {
    if (total >= Pricing.FreeShippingFrom) 0 else Pricing.ShippingFee
  }
}
