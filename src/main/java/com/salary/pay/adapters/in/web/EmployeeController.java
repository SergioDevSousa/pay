package com.salary.pay.adapters.in.web;

import com.salary.pay.adapters.in.web.request.EmployeeRequest;
import com.salary.pay.adapters.in.web.response.EmployeeResponse;
import com.salary.pay.ports.in.CreateEmployeeUseCase;
import com.salary.pay.ports.in.GetEmployeeUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final CreateEmployeeUseCase createEmployeeUseCase;
    private final GetEmployeeUseCase getEmployeeUseCase;

    public EmployeeController(CreateEmployeeUseCase createEmployeeUseCase, GetEmployeeUseCase getEmployeeUseCase) {
        this.createEmployeeUseCase = createEmployeeUseCase;
        this.getEmployeeUseCase = getEmployeeUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> createEmployee(@RequestBody EmployeeRequest request) {
        createEmployeeUseCase.createEmployee(request.getCpf(), request.getSalary());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable String cpf) {
        return getEmployeeUseCase.getEmployee(cpf)
                .map(EmployeeResponse::fromDomain)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
}
