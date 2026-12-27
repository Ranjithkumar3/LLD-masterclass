package designpatterns.builderpattern;

public class Tester {
    public static void main(String[] args) {
        User user = new User.Builder(1, "Rk Jd")
                .age(18)
                .phoneNumber("4567890")
                .build();

        System.out.println(user);
    }
}
