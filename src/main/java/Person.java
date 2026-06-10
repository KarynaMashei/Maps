import java.util.Objects;

public class Person implements Comparable<Person> {
    private String name;
    private int id;
    private double age;

    public Person(String name, int id, double age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    public String getName() { return name; }
    public int getId()      { return id; }
    public double getAge()  { return age; }

    public void setName(String name) { this.name = name; }
    public void setId(int id)        { this.id = id; }
    public void setAge(double age)   { this.age = age; }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(Person other) {
        int res = other.name.compareToIgnoreCase(this.name);
        if (res == 0)
            res = Integer.compare(id, other.id);
        return res;
    }
}