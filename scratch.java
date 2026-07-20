public class scratch {
    public static void main(String[] args) {
        String email = "duonganhdn2000@gmail.com";
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[A-Za-z]{2,6}$";
        System.out.println("Match: " + email.matches(regex));
    }
}
