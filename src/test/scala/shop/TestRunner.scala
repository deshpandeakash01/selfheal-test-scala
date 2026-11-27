package shop

/** Runs every test; exits with 1 if any check failed. */
object TestRunner {
  def main(args: Array[String]): Unit = {
    ShopTest.run()
    OrdersTest.run()
    if (Check.failures > 0) {
      System.err.println(s"${Check.failures} check(s) failed")
      sys.exit(1)
    }
    println("all checks passed")
  }
}
