package studentgradetracker;

public class Student {
    private final int id;
    private final String name;
    private final double javaMarks;
    private final double sqlMarks;
    private final double aptitudeMarks;

    public Student(int id, String name, double javaMarks,
                   double sqlMarks, double aptitudeMarks) {
        this.id = id;
        this.name = name;
        this.javaMarks = javaMarks;
        this.sqlMarks = sqlMarks;
        this.aptitudeMarks = aptitudeMarks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getJavaMarks() {
        return javaMarks;
    }

    public double getSqlMarks() {
        return sqlMarks;
    }

    public double getAptitudeMarks() {
        return aptitudeMarks;
    }

    public double getTotal() {
        return javaMarks + sqlMarks + aptitudeMarks;
    }

    public double getAverage() {
        return getTotal() / 3.0;
    }

    public double getHighestMark() {
        return Math.max(javaMarks, Math.max(sqlMarks, aptitudeMarks));
    }

    public double getLowestMark() {
        return Math.min(javaMarks, Math.min(sqlMarks, aptitudeMarks));
    }

    public String getGrade() {
        double average = getAverage();

        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }
}
