
public class Student {
    String name;
    int age;
    String group;

    public Student() {

    }

    public Student(String name, int age, String group) {
        this.name = name;
        this.age = age;
        this.group = group;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.group = "SE-0000";
    }
    public void toStudy(){
        System.out.println(this.name + "is studying");
    }
    //getters and setters


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
            this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getGroup() {
        return group;
    }
}

