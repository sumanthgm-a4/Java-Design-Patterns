public class Main {
    public static void main(String[] args) {
        User user = User.builder()
            .name("ahfsv")
            .age(27)
            .salary(27435.21F)
            .build();

        System.out.println(user);
    }
}
