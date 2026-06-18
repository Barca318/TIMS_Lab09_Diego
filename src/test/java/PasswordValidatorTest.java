import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    @Test
    public void testContraseñaInvalida() {

        PasswordValidator validator =
                new PasswordValidator();

        assertFalse(
                validator.validar("123")
        );
    }

    @Test
    public void testContraseñaValida() {

        PasswordValidator validator =
                new PasswordValidator();

        assertTrue(
                validator.validar("ClaveSegura123")
        );
    }
}