package shop

/** A tiny test helper: no test framework to download. */
object Check {
  var failures: Int = 0

  def equal(what: String, actual: Int, expected: Int): Unit = {
    if (actual != expected) {
      System.err.println(s"FAILED: $what == $expected (got $actual)")
      failures += 1
    }
  }
}
