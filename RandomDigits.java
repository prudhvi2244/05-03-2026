import java.util.random.RandomGenerator;

public class RandomDigits {
    public static void main(String[] args) {
        RandomGenerator generator = RandomGenerator.getDefault();
        System.out.print("4 OTP : ");
        System.out.print(generator.nextInt(9));
        System.out.print(generator.nextInt(9));
        System.out.print(generator.nextInt(9));
        System.out.print(generator.nextInt(9));
    }
}
