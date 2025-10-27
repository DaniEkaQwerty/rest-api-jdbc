package jiu.ac.rest_api_jdbc.controller;

import jiu.ac.rest_api_jdbc.model.Diseases;
import jiu.ac.rest_api_jdbc.service.DiseaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/diseases")
public class DiseasesController {

    @Autowired
    private DiseaseService diseasesService;

    @GetMapping("/hello")
    public String helloDiseases() {
        return "Hello Diseases!";
    }

    @GetMapping
    public List<Diseases> getAllDiseases() {
        return diseasesService.getAllDiseases();
    }

    @GetMapping("/{id}")
    public Diseases getDiseaseById(@PathVariable int id) {
        return diseasesService.getDiseaseById(id);
    }

    @PostMapping
    public String addDisease(@RequestBody Diseases disease) {
        diseasesService.addDisease(disease);
        return "Disease added successfully!";
    }

    @PutMapping("/{id}")
    public String updateDisease(@PathVariable int id, @RequestBody Diseases disease) {
        disease.setDiseases_id(id);
        diseasesService.updateDisease(disease);
        return "Disease updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteDisease(@PathVariable int id) {
        diseasesService.deleteDisease(id);
        return "Disease deleted successfully!";
    }
}
