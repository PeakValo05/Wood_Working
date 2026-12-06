package com.wood_working.business.repositories;

import org.springframework.data.repository.CrudRepository;

import com.wood_working.business.models.TableStyle;

public interface TableStyleRepository extends CrudRepository<TableStyle, Long> {
    
}
