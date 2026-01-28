package NgoTranNamKhanh;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        AccountService service = new AccountService();


        boolean result1 = service.registerAccount(
                "john123",
                "Pass@123",
                "john@example.com"
        );
        System.out.println("Case 1 (expected true): " + result1);


        boolean result2 = service.registerAccount(
                "",
                "Pass@123",
                "john@example.com"
        );
        System.out.println("Case 2 (expected false): " + result2);


        boolean result3 = service.registerAccount(
                "alice",
                "short",
                "alice@mail.com"
        );
        System.out.println("Case 3 (expected false): " + result3);


        boolean result4 = service.registerAccount(
                "bob123",
                "Password@1",
                "bobmail.com"
        );
        System.out.println("Case 4 (expected false): " + result4);


        boolean result5 = service.registerAccount(
                "carol",
                "Password@1",
                "carol@domain.com"
        );
        System.out.println("Case 5 (expected true): " + result5);
    }
}
