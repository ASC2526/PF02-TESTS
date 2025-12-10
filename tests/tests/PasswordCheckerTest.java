package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordCheckerTest {

    @Test
    public void testPasswordCorrecta() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check("Abc123Def", "Abc123Def");
        assertEquals(PasswordChecker.PASSWORD_OK, resultado);
    }

    @Test
    public void testPasswordVacia() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check("", "");
        assertEquals(PasswordChecker.ERR_BLANK, resultado);
    }

    @Test
    public void testPasswordNull() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check(null, null);
        assertEquals(PasswordChecker.ERR_BLANK, resultado);
    }

    @Test
    public void testPasswordIncorrectLength() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check("abc1", "abc1");
        assertEquals(PasswordChecker.ERR_LENGTH, resultado);
    }

    @Test
    public void testPasswordNoMatch() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check("Abc123Def", "Abc123Deg");
        assertEquals(PasswordChecker.ERR_NO_MATCH, resultado);
    }

    @Test
    public void testPasswordNoDigits() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check("AbcDefGh", "AbcDefGh");
        assertEquals(PasswordChecker.ERR_DIGITS, resultado);
    }

    @Test
    public void testPasswordNoMayusletters() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check("abc123de", "abc123de");
        assertEquals(PasswordChecker.ERR_UPPERS, resultado);
    }

    @Test
    public void testPasswordNoMinusLetters() {
        PasswordChecker checker = new PasswordChecker();
        int resultado = checker.check("ABC123DE", "ABC123DE");
        assertEquals(PasswordChecker.ERR_LOWERS, resultado);
    }


}
