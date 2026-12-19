import java.net.SocketOption;

public class Main {
    public static void main(String[] args){
        Student student1 = new Student();
        student1.setName("damir");
        System.out.println(student1.getName());
        student1.setAge(67);
        System.out.println(student1.getAge());
        student1.setGroup("se-2605");
        System.out.println(student1.getGroup());
    }
}