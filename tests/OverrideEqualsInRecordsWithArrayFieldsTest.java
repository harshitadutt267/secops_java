public record MyRecord(int[] values) {} // Relies on default equals, which may not compare array contents correctly.
