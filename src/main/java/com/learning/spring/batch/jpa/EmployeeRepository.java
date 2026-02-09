package com.learning.spring.batch.jpa;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Employee entity operations.
 * 
 * <p>This interface extends JpaRepository to provide comprehensive CRUD operations
 * and custom query methods for the Employee entity. Spring Data JPA will
 * automatically implement this interface at runtime, providing all the standard
 * database operations plus the custom query methods defined here.</p>
 * 
 * <p>The repository is used by the batch job to read employee data from the
 * database in a paginated manner, and can also be used for other employee-related
 * data access operations throughout the application.</p>
 * 
 * <p>Standard inherited operations include:</p>
 * <ul>
 *   <li>findAll() - retrieves all employees</li>
 *   <li>findById(Integer id) - retrieves an employee by ID</li>
 *   <li>save(Employee employee) - saves or updates an employee</li>
 *   <li>saveAll(Iterable employees) - saves multiple employees</li>
 *   <li>delete(Employee employee) - deletes an employee</li>
 *   <li>deleteById(Integer id) - deletes an employee by ID</li>
 *   <li>count() - counts total number of employees</li>
 *   <li>existsById(Integer id) - checks if an employee exists</li>
 * </ul>
 * 
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // ========================================
    // Query Methods by Single Field
    // ========================================

    /**
     * Finds an employee by their email address.
     * 
     * <p>This method is useful for checking if an email already exists
     * in the system or for authentication/lookup purposes.</p>
     * 
     * @param email the email address to search for (case-sensitive)
     * @return an Optional containing the employee if found, empty otherwise
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Finds all employees in a specific department.
     * 
     * <p>This method can be used to retrieve all employees belonging
     * to a particular department for reporting or management purposes.</p>
     * 
     * @param department the department name to search for (case-sensitive)
     * @return a list of employees in the specified department, empty list if none found
     */
    List<Employee> findByDepartment(String department);

    /**
     * Finds all employees with a specific job title.
     * 
     * <p>Useful for retrieving employees by their role or position
     * within the organization.</p>
     * 
     * @param jobTitle the job title to search for (case-sensitive)
     * @return a list of employees with the specified job title, empty list if none found
     */
    List<Employee> findByJobTitle(String jobTitle);

    /**
     * Finds all employees by their first name.
     * 
     * <p>This method performs a case-sensitive exact match on the first name.</p>
     * 
     * @param firstName the first name to search for
     * @return a list of employees with the specified first name
     */
    List<Employee> findByFirstName(String firstName);

    /**
     * Finds all employees by their last name.
     * 
     * <p>This method performs a case-sensitive exact match on the last name.</p>
     * 
     * @param lastName the last name to search for
     * @return a list of employees with the specified last name
     */
    List<Employee> findByLastName(String lastName);

    // ========================================
    // Query Methods with Multiple Conditions
    // ========================================

    /**
     * Finds all employees in a specific department with a specific job title.
     * 
     * <p>This method combines department and job title filters to narrow
     * down the search results.</p>
     * 
     * @param department the department name to filter by
     * @param jobTitle   the job title to filter by
     * @return a list of employees matching both criteria
     */
    List<Employee> findByDepartmentAndJobTitle(String department, String jobTitle);

    /**
     * Finds employees by first name and last name.
     * 
     * <p>Useful for finding a specific employee when you know their full name.</p>
     * 
     * @param firstName the first name to search for
     * @param lastName  the last name to search for
     * @return a list of employees matching both first and last name
     */
    List<Employee> findByFirstNameAndLastName(String firstName, String lastName);

    // ========================================
    // Query Methods with Salary Filters
    // ========================================

    /**
     * Finds all employees with a salary greater than the specified amount.
     * 
     * <p>This method is useful for identifying high-earning employees
     * or for salary analysis purposes.</p>
     * 
     * @param salary the minimum salary threshold
     * @return a list of employees with salary greater than the specified amount
     */
    List<Employee> findBySalaryGreaterThan(BigDecimal salary);

    /**
     * Finds all employees with a salary less than the specified amount.
     * 
     * <p>This method can be used for budget analysis or identifying
     * employees below certain salary thresholds.</p>
     * 
     * @param salary the maximum salary threshold
     * @return a list of employees with salary less than the specified amount
     */
    List<Employee> findBySalaryLessThan(BigDecimal salary);

    /**
     * Finds all employees with a salary between two specified amounts.
     * 
     * <p>Useful for salary band analysis or finding employees within
     * a specific compensation range.</p>
     * 
     * @param minSalary the minimum salary (inclusive)
     * @param maxSalary the maximum salary (inclusive)
     * @return a list of employees with salary in the specified range
     */
    List<Employee> findBySalaryBetween(BigDecimal minSalary, BigDecimal maxSalary);

    // ========================================
    // Query Methods with Date Filters
    // ========================================

    /**
     * Finds all employees hired after a specific date.
     * 
     * <p>This method is useful for identifying recent hires or
     * analyzing hiring trends over time.</p>
     * 
     * @param date the cutoff date (employees hired after this date will be returned)
     * @return a list of employees hired after the specified date
     */
    List<Employee> findByHireDateAfter(LocalDate date);

    /**
     * Finds all employees hired before a specific date.
     * 
     * <p>This method can be used to identify long-tenured employees
     * or for historical analysis.</p>
     * 
     * @param date the cutoff date (employees hired before this date will be returned)
     * @return a list of employees hired before the specified date
     */
    List<Employee> findByHireDateBefore(LocalDate date);

    /**
     * Finds all employees hired between two specific dates.
     * 
     * <p>Useful for analyzing hiring patterns during a specific time period.</p>
     * 
     * @param startDate the start date (inclusive)
     * @param endDate   the end date (inclusive)
     * @return a list of employees hired within the specified date range
     */
    List<Employee> findByHireDateBetween(LocalDate startDate, LocalDate endDate);

    // ========================================
    // Custom JPQL Queries
    // ========================================

    /**
     * Finds all employees in a specific department ordered by salary descending.
     * 
     * <p>This custom query retrieves employees from a department and orders
     * them by their salary from highest to lowest.</p>
     * 
     * @param department the department name to filter by
     * @return a list of employees in the department, ordered by salary (high to low)
     */
    @Query("SELECT e FROM Employee e WHERE e.department = :department ORDER BY e.salary DESC")
    List<Employee> findByDepartmentOrderBySalaryDesc(@Param("department") String department);

    /**
     * Finds all employees hired in a specific year.
     * 
     * <p>This query uses the YEAR function to extract the year from the hire date
     * and compare it with the specified year.</p>
     * 
     * @param year the year to search for (e.g., 2023)
     * @return a list of employees hired in the specified year
     */
    @Query("SELECT e FROM Employee e WHERE YEAR(e.hireDate) = :year")
    List<Employee> findByHireYear(@Param("year") int year);

    /**
     * Calculates the average salary for a specific department.
     * 
     * <p>This aggregation query computes the average salary across all
     * employees in the specified department.</p>
     * 
     * @param department the department name to calculate average for
     * @return the average salary for the department, or null if department has no employees
     */
    @Query("SELECT AVG(e.salary) FROM Employee e WHERE e.department = :department")
    BigDecimal findAverageSalaryByDepartment(@Param("department") String department);

    /**
     * Counts the number of employees in a specific department.
     * 
     * <p>This query provides a count of employees belonging to the
     * specified department.</p>
     * 
     * @param department the department name to count employees for
     * @return the number of employees in the department
     */
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department = :department")
    Long countByDepartment(@Param("department") String department);

    /**
     * Finds employees whose first name or last name contains the search term (case-insensitive).
     * 
     * <p>This query performs a case-insensitive partial match on both
     * first name and last name fields.</p>
     * 
     * @param searchTerm the term to search for in employee names
     * @return a list of employees whose first or last name contains the search term
     */
    @Query("SELECT e FROM Employee e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Employee> searchByName(@Param("searchTerm") String searchTerm);

    /**
     * Finds the top N highest-paid employees.
     * 
     * <p>This query retrieves a specified number of employees with the
     * highest salaries, ordered from highest to lowest.</p>
     * 
     * @param limit the maximum number of employees to return
     * @return a list of the highest-paid employees (up to the specified limit)
     */
    //@Query(value = "SELECT * FROM employee ORDER BY salary DESC LIMIT :limit", nativeQuery = true)
    List<Employee> findTopNBySalary(@Param("limit") int limit);

    /**
     * Finds all distinct departments in the employee table.
     * 
     * <p>This query retrieves a list of all unique department names,
     * useful for populating dropdown lists or department reports.</p>
     * 
     * @return a list of distinct department names
     */
    @Query("SELECT DISTINCT e.department FROM Employee e WHERE e.department IS NOT NULL ORDER BY e.department")
    List<String> findAllDepartments();

    /**
     * Finds all distinct job titles in the employee table.
     * 
     * <p>This query retrieves a list of all unique job titles,
     * useful for HR reports or job title management.</p>
     * 
     * @return a list of distinct job titles
     */
    @Query("SELECT DISTINCT e.jobTitle FROM Employee e WHERE e.jobTitle IS NOT NULL ORDER BY e.jobTitle")
    List<String> findAllJobTitles();

    // ========================================
    // Existence Check Methods
    // ========================================

    /**
     * Checks if an employee exists with the specified email address.
     * 
     * <p>This method is more efficient than findByEmail when you only
     * need to verify existence without retrieving the full entity.</p>
     * 
     * @param email the email address to check
     * @return true if an employee with the email exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Checks if any employees exist in the specified department.
     * 
     * <p>Efficient method to verify if a department has any employees
     * without retrieving the actual employee records.</p>
     * 
     * @param department the department name to check
     * @return true if the department has at least one employee, false otherwise
     */
    boolean existsByDepartment(String department);
}
