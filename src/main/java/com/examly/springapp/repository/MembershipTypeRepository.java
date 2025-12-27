package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.MembershipType;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Integer> {

    List<MembershipType> findByTypeName(String typeName);
    List<MembershipType> findByPriceBetween(double min, double max);
    List<MembershipType> findByPriceLessThan(double price);
    List<MembershipType> findByDurationInMonthsGreaterThan(int duration);
}

