import java.util.Objects;

public class Student {
    private static int count;
    private int id;
    private String fullName;
    private int age;
    private int schoolClass;
    private Subjects.Subject favoriteSubject;

    public Student(String fullName, int age, int schoolClass, Subjects.Subject favoriteSubject) {
        this.id=count++;
        this.fullName = fullName;
        this.age = age;
        this.schoolClass = schoolClass;
        this.favoriteSubject = favoriteSubject;
    }

    public Student() {
    }

    public static void setCount(int count) {
        Student.count = count;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSchoolClass() {
        return schoolClass;
    }

    public void setSchoolClass(int schoolClass) {
        this.schoolClass = schoolClass;
    }

    public Subjects.Subject getFavoriteSubject() {
        return favoriteSubject;
    }

    public void setFavoriteSubject(Subjects.Subject favoriteSubject) {
        this.favoriteSubject = favoriteSubject;
    }

    public static int getCount() {
        return count;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                ", schoolClass=" + schoolClass +
                ", favoriteSubject=" + favoriteSubject +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id && age == student.age && schoolClass == student.schoolClass && Objects.equals(fullName, student.fullName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fullName, age, schoolClass);
    }
}
