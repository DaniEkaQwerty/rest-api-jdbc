package jiu.ac.rest_api_jdbc.repository;

import jiu.ac.rest_api_jdbc.model.Diseases;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class DiseasesRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Diseases> findAll() {
        String sql = "SELECT * FROM diseases";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Diseases.class));
    }

    public Diseases findById(int id) {
        String sql = "SELECT * FROM diseases WHERE diseases_id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Diseases.class), id);
    }

    public int save(Diseases diseases) {
        String sql = "INSERT INTO diseases (diseases_name) VALUES (?)";
        return jdbcTemplate.update(sql, diseases.getDiseases_name());
    }

    public int update(Diseases diseases) {
        String sql = "UPDATE diseases SET diseases_name = ? WHERE diseases_id = ?";
        return jdbcTemplate.update(sql, diseases.getDiseases_name(), diseases.getDiseases_id());
    }

    public int delete(int id) {
        String sql = "DELETE FROM diseases WHERE diseases_id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
