
public interface Rule<T> {
	boolean validate(T value);
	String getErrorMessage();
}
