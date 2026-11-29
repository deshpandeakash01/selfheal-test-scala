package shop

/** Shared constants. Prices are whole cents, so all arithmetic is exact. */
object Pricing {
  /** Tax rate in percent. */
  val DefaultTaxRate: Int = 18

  /** Order total (cents) from which shipping is free. */
  val FreeShippingFrom: Int = 50000

  /** Shipping fee (cents) below the threshold. */
  val ShippingFee: Int = 4900
}
