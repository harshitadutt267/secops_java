public record MaintainabilityAvoidSerialVersionUIDZeroInRecordsTest(String name) {
    private static final long serialVersionUID = 0L; // Noncompliant
}