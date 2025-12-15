class Student {
    private int id;
    private String name;
    private int marks;
    private String course;

    public Student(int id, String name, int marks, String course) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Marks: " + marks +
               ", Course: " + course;
    }
}
