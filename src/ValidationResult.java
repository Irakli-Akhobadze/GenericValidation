import java.util.List;

public class ValidationResult<T> {
	private T validatedObject;
	private boolean valid;
	private List<String> errors;
	private ValidationSeverity severity;
	
	public ValidationResult(T validatedObject, boolean valid, List<String> errors, ValidationSeverity severity) {
	        this.validatedObject = validatedObject;
	        this.valid = valid;
	        this.errors = errors;
	        this.severity = severity;
    }
	
	public void printResult() {
        System.out.println("ობიექტი: " + validatedObject);
        System.out.println("ვალიდურია: " + valid);
        System.out.println("მნიშვნელობის დონე: " + severity.getDescription());

        if (errors.isEmpty()) {
            System.out.println("შეცდომები არ არის!");
        } else {
            System.out.println("შეცდომები:");
            
            for (String error : errors) {
                System.out.println(error);
            }
        }
    }
}
