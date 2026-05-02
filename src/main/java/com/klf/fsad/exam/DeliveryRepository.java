package com.klf.fsad.exam;

import org.springframework.data.jpa.repository.*;
import org.springframework.transaction.annotation.Transactional;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> {

    @Transactional
    @Modifying
    @Query("delete from Delivery d where d.id = ?1")
    int deleteByIdHQL(int id);
}