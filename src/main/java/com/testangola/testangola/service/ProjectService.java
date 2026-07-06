package com.testangola.testangola.service;

import com.testangola.testangola.dto.ProjectRequest;
import com.testangola.testangola.models.Employee;
import com.testangola.testangola.models.Project;
import com.testangola.testangola.models.WorkAreaFacilityPlatform;
import com.testangola.testangola.repository.EmployeeRepository;
import com.testangola.testangola.repository.ProjectRepository;
import com.testangola.testangola.repository.WorkAreaFacilityPlatformRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final EmployeeRepository employeeRepository;
    private final WorkAreaFacilityPlatformRepository workAreaFacilityPlatformRepository;

    public ProjectService(
            ProjectRepository projectRepository,
            EmployeeRepository employeeRepository,
            WorkAreaFacilityPlatformRepository workAreaFacilityPlatformRepository
    ) {
        this.projectRepository = projectRepository;
        this.employeeRepository = employeeRepository;
        this.workAreaFacilityPlatformRepository = workAreaFacilityPlatformRepository;
    }

    public List<Project> findAll() {
        return projectRepository.findAll();
    }

    public Optional<Project> findById(Long id) {
        return projectRepository.findById(id);
    }

    public Project save(Project project) {
        return projectRepository.save(project);
    }

    public Project create(ProjectRequest request) {
        Project project = new Project();
        applyRequest(project, request);

        Project savedProject = projectRepository.save(project);
        if (request.getEmployeeIds() != null) {
            updateProjectEmployees(savedProject, request.getEmployeeIds());
        }

        return savedProject;
    }

    public Optional<Project> update(Long id, ProjectRequest request) {
        return projectRepository.findById(id)
                .map(project -> {
                    applyRequest(project, request);
                    Project savedProject = projectRepository.save(project);

                    if (request.getEmployeeIds() != null) {
                        updateProjectEmployees(savedProject, request.getEmployeeIds());
                    }

                    return savedProject;
                });
    }

    public void deleteById(Long id) {
        projectRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return projectRepository.existsById(id);
    }

    private void applyRequest(Project project, ProjectRequest request) {
        project.setProjectName(request.getProjectName());
        project.setWorkOrder(request.getWorkOrder());
        project.setChargeCodeAfeCostCenter(request.getChargeCodeAfeCostCenter());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());

        if (request.getFacilityPlatformId() == null) {
            project.setFacilityPlatform(null);
            return;
        }

        WorkAreaFacilityPlatform facilityPlatform = workAreaFacilityPlatformRepository
                .findById(request.getFacilityPlatformId())
                .orElseThrow(() -> new IllegalArgumentException("Facility platform not found"));
        project.setFacilityPlatform(facilityPlatform);
    }

    private void updateProjectEmployees(Project project, List<Long> employeeIds) {
        List<Employee> currentEmployees = employeeRepository.findByProjectId(project.getId());
        currentEmployees.forEach(employee -> employee.setProject(null));
        employeeRepository.saveAll(currentEmployees);

        List<Employee> employees = new ArrayList<>(employeeRepository.findAllById(employeeIds));
        validateEmployeeIds(employeeIds, employees);

        employees.forEach(employee -> employee.setProject(project));
        employeeRepository.saveAll(employees);

        project.setEmployees(employees);
    }

    private void validateEmployeeIds(List<Long> employeeIds, List<Employee> employees) {
        Set<Long> foundIds = new HashSet<>();
        employees.forEach(employee -> foundIds.add(employee.getId()));

        List<Long> missingIds = employeeIds.stream()
                .filter(id -> !foundIds.contains(id))
                .toList();

        if (!missingIds.isEmpty()) {
            throw new IllegalArgumentException("Employees not found: " + missingIds);
        }
    }
}
