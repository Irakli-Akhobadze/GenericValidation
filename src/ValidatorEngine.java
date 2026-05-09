import java.util.List;
import java.util.ArrayList;

public class ValidatorEngine {
	public <T> ValidationResult<T> validate(T obj, List<Rule<T>> rules, ValidationSeverity severity) {
		 List<String> errors = new ArrayList<>();

	        for (Rule<T> rule : rules) {

	            if (!rule.validate(obj)) {
	                errors.add(rule.getErrorMessage());
	            }
	        }

	        boolean isValid = errors.isEmpty();
	        
	        return new ValidationResult<>(obj,isValid,errors,severity);
	}
}
