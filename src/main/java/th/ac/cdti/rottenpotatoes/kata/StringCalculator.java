package th.ac.cdti.rottenpotatoes.kata;

public final class StringCalculator {

  private StringCalculator() {}

public static int add(String numbers) {
  if (numbers.isEmpty()) {
    return 0;
  }
  int sum = 0;
  for (String part : numbers.split("[,\n]")) {
    sum += Integer.parseInt(part);
  }
  return sum;
}
}