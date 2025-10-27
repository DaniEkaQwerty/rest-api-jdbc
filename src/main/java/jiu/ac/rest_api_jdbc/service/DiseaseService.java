package jiu.ac.rest_api_jdbc.service;

import jiu.ac.rest_api_jdbc.model.Diseases;
import jiu.ac.rest_api_jdbc.repository.DiseasesRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class DiseaseService {
    @Autowired
    private DiseasesRepository diseasesRepository;

    public List<Diseases> getAllDiseases() {
        return diseasesRepository.findAll();
    }

    public Diseases getDiseaseById(int id) {
        return diseasesRepository.findById(id);
    }

    public int addDisease(Diseases diseases) {
        return diseasesRepository.save(diseases);
    }

    public int updateDisease(Diseases diseases) {
        return diseasesRepository.update(diseases);
    }

    public int deleteDisease(int id) {
        return diseasesRepository.delete(id);
    }
}
