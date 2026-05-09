package com.estore.billing.repository;

import com.estore.billing.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {

    @Query("""
        select distinct o from CustomerOrder o
        left join fetch o.user
        left join fetch o.items i
        left join fetch i.product
        where o.user.id = :userId
        order by o.orderDate desc
    """)
    List<CustomerOrder> findByUserIdWithItems(@Param("userId") Long userId);

    @Query("""
        select distinct o from CustomerOrder o
        left join fetch o.user
        left join fetch o.items i
        left join fetch i.product
        where o.id = :id
    """)
    Optional<CustomerOrder> findByIdWithItems(@Param("id") Long id);
}