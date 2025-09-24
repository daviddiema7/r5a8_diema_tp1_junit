package r5a08.example.project;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserGreatingTest {

    @Test
    public void when_titi_parameter_should_return_correct_greating(){

        String actual = UserGreating.formatGreating("titi");
        String expected = "Bonjour, titi";

        Assertions.assertEquals(expected, actual);

        @Test
        public void when_name_parameter_should_return_correct_greating_with_parameter_value(){

            String actual = UserGreating.formatGreating("tata");
            String expected = "Bonjour, tata";

            Assertions.assertEquals(expected,actual);
        }
    }
}
