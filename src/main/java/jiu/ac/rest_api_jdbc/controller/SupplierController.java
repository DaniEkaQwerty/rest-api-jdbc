package jiu.ac.rest_api_jdbc.controller;

import jiu.ac.rest_api_jdbc.model.Supplier;
import jiu.ac.rest_api_jdbc.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping("/hello")
    public String helloSupplier() {
        return "Hello Suppliers!";
    }

    @GetMapping
    public List<Supplier> getSuppliers() {
        return supplierService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public Supplier getSupplierById(@PathVariable int id) {
        return supplierService.getSupplierById(id);
    }

    @PostMapping
    public String addSupplier(@RequestBody Supplier supplier) {
        supplierService.addSupplier(supplier);
        return "Supplier added successfully!";
    }

    @PutMapping("/{id}")
    public String updateSupplier(@PathVariable int id, @RequestBody Supplier supplier) {
        supplier.setSupplierId(id);
        supplierService.updateSupplier(supplier);
        return "Supplier updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteSupplier(@PathVariable int id) {
        supplierService.deleteSupplier(id);
        return "Supplier deleted successfully!";
    }
}

