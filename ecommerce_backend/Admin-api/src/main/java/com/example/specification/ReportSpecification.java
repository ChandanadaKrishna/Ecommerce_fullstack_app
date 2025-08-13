package com.example.specification;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.data.jpa.domain.Specification;

import com.example.entity.Order;

public class ReportSpecification {
	public static Specification<Order> hasEmail(String email) {
        return (root, query, criteriaBuilder) -> {
            if (email == null || email.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("email"), email); 
        };
    }

    // Specification to filter by start date (using 'startdate')
    public static Specification<Order> hasStartDate(LocalDate localDate) {
        return (root, query, criteriaBuilder) -> {
            if (localDate == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.greaterThanOrEqualTo(root.get("creationDate"), localDate); // Using 'createdDate'
        };
    }

    // Specification to filter by end date (using 'enddate')
    public static Specification<Order> hasEndDate(LocalDate localDate) {
        return (root, query, criteriaBuilder) -> {
            if (localDate == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.lessThanOrEqualTo(root.get("creationDate"), localDate); // Using 'createdDate'
        };
    }
}
