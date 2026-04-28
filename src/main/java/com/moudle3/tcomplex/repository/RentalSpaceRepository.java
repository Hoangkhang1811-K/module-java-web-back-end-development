package com.moudle3.tcomplex.repository;

import com.moudle3.tcomplex.model.RentalSpace;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RentalSpaceRepository extends BaseRepository {
    private static final String INSERT_SQL = "INSERT INTO rental_space " +
            "(code, area, status, floor, office_type, description, rent_price, start_date, end_date) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String EXISTS_BY_CODE_SQL = "SELECT 1 FROM rental_space WHERE code = ?";
    private static final String DELETE_SQL = "DELETE FROM rental_space WHERE code = ?";
    private static final String FIND_BY_CODE_SQL = "SELECT * FROM rental_space WHERE code = ?";

    public List<RentalSpace> findAll(String officeType, String maxPrice, String floor) {
        StringBuilder sql = new StringBuilder("SELECT * FROM rental_space WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (officeType != null && !officeType.trim().isEmpty()) {
            sql.append(" AND office_type = ?");
            params.add(officeType.trim());
        }
        if (maxPrice != null && !maxPrice.trim().isEmpty()) {
            sql.append(" AND rent_price <= ?");
            params.add(maxPrice.trim());
        }
        if (floor != null && !floor.trim().isEmpty()) {
            sql.append(" AND floor = ?");
            params.add(floor.trim());
        }
        sql.append(" ORDER BY area ASC");

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                statement.setObject(i + 1, params.get(i));
            }
            ResultSet resultSet = statement.executeQuery();
            List<RentalSpace> rentalSpaces = new ArrayList<>();
            while (resultSet.next()) {
                rentalSpaces.add(mapRow(resultSet));
            }
            return rentalSpaces;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot query rental spaces", e);
        }
    }

    public boolean existsByCode(String code) {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(EXISTS_BY_CODE_SQL)) {
            statement.setString(1, code);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            throw new RuntimeException("Cannot check code existence", e);
        }
    }

    public void save(RentalSpace rentalSpace) {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {
            statement.setString(1, rentalSpace.getCode());
            statement.setDouble(2, rentalSpace.getArea());
            statement.setString(3, rentalSpace.getStatus());
            statement.setInt(4, rentalSpace.getFloor());
            statement.setString(5, rentalSpace.getOfficeType());
            statement.setString(6, rentalSpace.getDescription());
            statement.setBigDecimal(7, rentalSpace.getRentPrice());
            statement.setDate(8, Date.valueOf(rentalSpace.getStartDate()));
            statement.setDate(9, Date.valueOf(rentalSpace.getEndDate()));
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Cannot save rental space", e);
        }
    }

    public RentalSpace findByCode(String code) {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_CODE_SQL)) {
            statement.setString(1, code);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return mapRow(resultSet);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot find rental space", e);
        }
    }

    public void deleteByCode(String code) {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setString(1, code);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Cannot delete rental space", e);
        }
    }

    private RentalSpace mapRow(ResultSet resultSet) throws SQLException {
        RentalSpace rentalSpace = new RentalSpace();
        rentalSpace.setCode(resultSet.getString("code"));
        rentalSpace.setArea(resultSet.getDouble("area"));
        rentalSpace.setStatus(resultSet.getString("status"));
        rentalSpace.setFloor(resultSet.getInt("floor"));
        rentalSpace.setOfficeType(resultSet.getString("office_type"));
        rentalSpace.setDescription(resultSet.getString("description"));
        rentalSpace.setRentPrice(resultSet.getBigDecimal("rent_price"));
        rentalSpace.setStartDate(resultSet.getDate("start_date").toLocalDate());
        rentalSpace.setEndDate(resultSet.getDate("end_date").toLocalDate());
        return rentalSpace;
    }
}
