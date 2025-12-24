package Controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Model.Employee;


@RestController
@RequestMapping("/employees")
public class EmployeeController {
	private Map<Integer,Employee>employeeMap=new HashMap<>();
	
	//CREATE employees
	@PostMapping
	public String addEmployee(@RequestBody Employee employee) {
		employeeMap.put(employee.getId(),employee);
		return "Employees added Successfully";
		
	}
	//READ all Employees
	@GetMapping
	public Collection<Employee>getAllEmployees(){
		return employeeMap.values();
	}
	//REad employeeById
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable int id) {
		return employeeMap.get(id);
	}
	
	//UPDATE
	
//	@PutMapping("/{id}")
//	public String updateEmployee(@PathVariable int id,@RequestBody Employee employee) {
//		if(employeeMap.containsKey(id)) {
//			return "Employee not found";
//		}
//		employeeMap.put(id,employee);
//		return"Employee updated Successfully";
//	}
	@PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable int id,
            @RequestBody Employee updatedEmployee) {

        Employee existingEmployee = employeeMap.get(id);

        if (existingEmployee == null) {
            return null; // or throw exception
        }

        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setRole(updatedEmployee.getRole());
        existingEmployee.setSalary(updatedEmployee.getSalary());

        return existingEmployee;
    }
	//DELETE
	@DeleteMapping("/{id}")
		public String deleteEmployee(@PathVariable int id) {
			employeeMap.remove(id);
			return "Employee deleted successfully";
		}
	}

