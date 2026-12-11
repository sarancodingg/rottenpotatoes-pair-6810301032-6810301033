package th.ac.cdti.rottenpotatoes.kata;

public final class StringCalculator {

  private StringCalculator() {}
/**
   * Sums the numbers in {@code numbers}.
   *
   * @param numbers zero or more integers separated by a comma or a newline
   * @return 0 for the empty string, otherwise the sum of all numbers
   * @throws NullPointerException if {@code numbers} is null
   * @throws IllegalArgumentException if any number is negative; the message lists every negative
   *     number, for example {@code "negatives not allowed: -2, -3"}
   * @throws NumberFormatException if a token is not an integer
   */
public static int add(String numbers) {
  if (numbers.isEmpty()) {
    return 0;
  }
  int sum = 0;
  java.util.List<String> negatives = new java.util.ArrayList<>();
  for (String part : numbers.split("[,\n]")) {
    int value = Integer.parseInt(part);
    if (value < 0) {
      negatives.add(part);
    }
    sum += value;
  }
  if (!negatives.isEmpty()) {
    throw new IllegalArgumentException(
        "negatives not allowed: " + String.join(", ", negatives));
  }
  return sum;
}
}