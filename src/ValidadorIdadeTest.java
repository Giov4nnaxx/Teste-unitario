import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorIdadeTest {
    @Test
    void TestmaiorDeIdade() {
        // Arrange

        ValidadorIdade validadorIdade = new ValidadorIdade();
        // Act

        boolean resultadoIgual = validadorIdade.maiorDeIdade(18);

        // Assert
        assertEquals(true,resultadoIgual, "18 é maior de idade e deveria passar");

        boolean resultadoMaior = validadorIdade.maiorDeIdade(19);

        assertEquals(true,resultadoMaior, "19 é maior de idade e deveria passar");

        boolean resultadoMenor = validadorIdade.maiorDeIdade(17);

        assertEquals(false,resultadoMenor, "17 é menor de idade e não deveria passar");
    }
}
