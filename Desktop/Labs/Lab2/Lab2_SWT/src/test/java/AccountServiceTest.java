import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import NgoTranNamKhanh.AccountService;

public class AccountServiceTest {

    @ParameterizedTest
    @CsvFileSource(
            resources = "/test-data.csv",
            numLinesToSkip = 1
    )
    void testRegisterAccount(
            String username,
            String password,
            String email,
            boolean expected
    ) {

        AccountService service = new AccountService();

        boolean actual = service.registerAccount(username, password, email);

        assertEquals(expected, actual);
    }
}
