package shop

/** Tax and discounts. */
object Shop {
  /** Add tax at the given rate: 10000 becomes 11800 at 18%. */
  def addTax(amount: Int, ratePercent: Int = Pricing.DefaultTaxRate): Int = {
    amount * (100 + ratePercent) / 100
  }

  /** Take a percentage off: 10000 becomes 9000 at 10%. */
  def applyDiscount(amount: Int, percent: Int): Int = {
    amount * (100 - percent) / 100
  }
}
