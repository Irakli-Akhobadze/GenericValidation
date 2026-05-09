
public enum ValidationSeverity {
	CRITICAL_MISTAKE {
		public String getMessage() {
			return "critical error has occured - operation can't continue!";
		}
	}
	
	WARNING {
		public String getMessage() {
			return "warning! check values carefully!";
		}
	}
	
	INFORMATIVE_MESSAGE {
		public String getMessage() {
			return "informative message!";
		}
	}
	
	
	
}
