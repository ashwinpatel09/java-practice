package dao;
import java.util.List;

import model.Employee;

public interface Dao {
       public void addEmployee(Employee emp);
       public Employee getEmployee(int id);
       public List<Employee> getAll();
}
