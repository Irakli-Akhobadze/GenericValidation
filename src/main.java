import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main(String[] args) {

        User user = new User(" ", 30);

        List<Rule<User>> rules = new ArrayList<>();

        rules.add(new Rule<User>() {
            public boolean validate(User u) {
                return u.getName() != null && !u.getName().isEmpty();
            }

            public String getErrorMessage() {
                return "სახელის ველი ცარიელია!";
            }
        });

        rules.add(new Rule<User>() {
            public boolean validate(User u) {
                return u.getAge() >= 18;
            }

            public String getErrorMessage() {
                return "18 წლის მაინც უნდა იყო!";
            }
        });

        ValidatorEngine engine = new ValidatorEngine();

        ValidationResult<User> result =
                engine.validate(user, rules, ValidationSeverity.CRITICAL);

        result.printResult();
    }
}
