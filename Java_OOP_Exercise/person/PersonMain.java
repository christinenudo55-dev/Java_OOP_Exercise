package person;
public class PersonMain {
    public static void main(String[] args) {
        
        Person person = new Person("Christine Nudo", 19);
        Person person2 = new Person("Michelle Nudo", 21);
        
        System.out.println("Person's Name & Age");
       
        System.out.println(person.getName() + "\t\t" + person.getAge());
        System.out.println(person2.getName() + "\t\t" + person2.getAge());
    }
}
