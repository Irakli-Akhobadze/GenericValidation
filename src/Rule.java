
public interface Rule<T> {
	boolean validation(T value);
	String getErrorMessage();
}
