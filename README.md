# Self-heal test repository: Scala 3 (compiler only)

A small shop library (prices in cents: tax, discounts, order lines, free
shipping) with a lint job and a test job, used to test the self-healing CI
agent on Scala 3 (compiler only). It is broken on purpose, one case at a time, and the
agent is expected to repair it.

## Set-up (once)

1. Create an empty GitHub repository, e.g. `selfheal-test-scala`, and push these files
   to `main` - but NOT `break_it.py` (it is in `.gitignore`; it is the answer key).
2. Move `ci.yml` and `self-heal.yml` into `.github/workflows/`.
3. Add the secrets `SELF_HEAL_TOKEN` and `GOOGLE_API_KEY` (as for selfheal-test).
4. Check that CI is GREEN on `main` before breaking anything.

## Cases

`python break_it.py --list` shows them: easy, medium, hard (see the project's
test_repos/README.md for what each level tests).

## Run the checks locally

    scalac -Werror -Wunused:all -d build/lint $(find src/main/scala -name '*.scala')
    scalac -d build/classes $(find src -name '*.scala')
    java -cp "build/classes:$SCALA_HOME/lib/*" shop.TestRunner

## Layout

    src/main/scala/shop/           the code (Pricing, Shop, Orders)
    src/test/scala/shop/           tests and a tiny runner (no framework to download)
