package org.learning.streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmpStream {

    public static List<Employee> EmployeeList(){
        ArrayList<Employee> employeeArrayList= new ArrayList<Employee>();
        Employee e1=new Employee(1,"Gopal",8764536728291L,18);
        Employee e2=new Employee(2,"Raju",8764536728291L,14);
        Employee e3=new Employee(3,"Syam",8764536728291L,32);
        Employee e4=new Employee(3,"Ravi",88495946728291L,34);
        Employee e5=new Employee(4,"Siva",87384939428291L,26);
        Employee e6=new Employee(5,"Venu",87938465728291L,18);
        employeeArrayList.add(e1);
        employeeArrayList.add(e2);
        employeeArrayList.add(e3);
        employeeArrayList.add(e4);
        employeeArrayList.add(e5);
        employeeArrayList.add(e6);

        return employeeArrayList;

    }

    public static List<Employee> getLast2Employees(List<Employee> employeeList){
        List<Employee> empList=employeeList.stream()
                .filter(e->e.getAge()>20 && e.getId()>2)
                .sorted(Comparator.comparingInt(Employee::getId).reversed())
                .collect(Collectors.toList());
       return empList;
    }


    public static void main(String[] args) {
        //get first 2 employees age greater than 20
//        EmployeeList().stream()
//                .filter(e->e.getAge()>20)
//                .limit(2)
//                .forEach(employee -> System.out.println(employee));
            getLast2Employees(EmployeeList()).stream()
                    .limit(2)
                    .forEach(e-> System.out.println(e));;


    }
}
