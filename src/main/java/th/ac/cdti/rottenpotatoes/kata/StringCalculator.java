package th.ac.cdti.rottenpotatoes.kata;

public final class StringCalculator {

  private StringCalculator() {}

  public static int add(String numbers) {
    if (numbers.isEmpty()) {
    return 0;
  }
  return Integer.parseInt(numbers);
}
}