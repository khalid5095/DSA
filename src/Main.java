import java.util.HashMap;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        HashMap<Employee,String> map=new HashMap<>();
        Employee e1=new Employee(1,"Khalid");
        Employee e2=new Employee(2,"Saquib");
        Employee e3=new Employee(3,"Hozaifa");
        map.put(e1,"Developer");
        map.put(e2,"Tester");
        map.put(e3,"Engineer");
        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());
        System.out.println(e3.hashCode());
    }
}
class Employee{
    int id;
    String name;
    Employee(int id, String name){
        this.id=id;
        this.name=name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj){
            return true;
        }
        if (obj==null || getClass() != obj.getClass()){
            return false;
        }
        Employee emp=(Employee) obj;
        return id == emp.id &&
                Objects.equals(name, emp.name);
    }
    @Override
    public int hashCode() {
       // return Objects.hash(id, name);
        return 211;
    }
}