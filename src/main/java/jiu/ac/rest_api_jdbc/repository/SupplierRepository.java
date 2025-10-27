package jiu.ac.rest_api_jdbc.repository;

import jiu.ac.rest_api_jdbc.model.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class SupplierRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Supplier> supplierRowMapper = new RowMapper<Supplier>() {
        @Override
        public Supplier mapRow(ResultSet rs, int rowNum) throws SQLException {
            Supplier supplier = new Supplier();
            supplier.setSupplierId(rs.getInt("supplier_id"));
            supplier.setSupplierName(rs.getString("supplier_name"));
            supplier.setAddress(rs.getString("address"));
            supplier.setContact(rs.getString("contact"));
            return supplier;
        }
    };


    public List<Supplier> findAll() {
        String sql = "SELECT * FROM suppliers";
        return jdbcTemplate.query(sql, supplierRowMapper);
    }


    public Supplier findById(int id) {
        String sql = "SELECT * FROM suppliers WHERE supplier_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, supplierRowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public int save(Supplier supplier) {
        String sql = "INSERT INTO suppliers (supplier_name, address, contact) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql,
                supplier.getSupplierName(),
                supplier.getAddress(),
                supplier.getContact());
    }

    public int update(Supplier supplier) {
        return jdbcTemplate.update(
                "UPDATE suppliers SET supplier_name = ?, address = ?, contact = ? WHERE supplier_id = ?",
                supplier.getSupplierName(), supplier.getAddress(), supplier.getContact(), supplier.getSupplierId()
        );
    }

    public int delete(int id) {
        String sql = "DELETE FROM suppliers WHERE supplier_id = ?";
        return jdbcTemplate.update(sql, id);
    }

    public boolean existsById(int id) {
        String sql = "SELECT COUNT(*) FROM suppliers WHERE supplier_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }
}
