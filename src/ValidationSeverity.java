
enum ValidationSeverity {
    CRITICAL {
        @Override
        public String getDescription() {
            return "კრიტიკული შეცდომა";
        }
    },

    WARNING {
        @Override
        public String getDescription() {
            return "გაფრთხილება";
        }
    },

    INFO {
        @Override
        public String getDescription() {
            return "ინფორმაციული შეტყობინება";
        }
    };

    public abstract String getDescription();
}
