package com.boot.jdbc.dao;

import com.boot.jdbc.bo.BikeBo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BikeDao {

    private final String GET_ALL_BIKES = "select bike_no,bike_name,bike_color,bike_model from bike";

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<BikeBo> getBikes()
    {
        return jdbcTemplate.query(GET_ALL_BIKES,(rs,rowNo)->{
            return new BikeBo(rs.getInt(1),rs.getString(2),
                    rs.getString(3),rs.getString(4));
        });
    }
}
