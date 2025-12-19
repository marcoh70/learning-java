package org.java.java17.assignment.records;

public record LecturerRecord(String name, Integer age, Faculty faculty, Department department) {


    public LecturerRecord {
        if (name.isBlank() || age < 0) {
            throw new IllegalArgumentException("""
                    Illegal arment passed:
                    "name:" %s,
                    "age:" %s
                    """.formatted(name, age));
        }
    }

    public void hasPhd() {

    }
}
