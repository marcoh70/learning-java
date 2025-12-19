package org.java.java17.assignment.records;

public sealed interface Educational permits Faculty{
}

abstract sealed class Faculty implements Educational {}

final class EngineeringFaculty extends Faculty {}
final class HumanitiesFaculty extends Faculty {}

abstract sealed class Department {}

final class ComputerEngineeringDept extends Department {
    public void compEng() {}
    public String toString() {
        return "";
    }
}
final class SocialCareDept extends Department {
    public void socialCare() {}
    public String toString() { return ""; }
}
final class SoftwareEngineeringDept extends Department{
    public void swEng() {}
    public String toString () { return ""; }
}
final class AccountingDept extends Department {
    public void accounting () {}
    public String toString () { return ""; }
}