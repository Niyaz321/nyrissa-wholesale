package com.nyrissa.wholesale_portal.repository;

import com.nyrissa.wholesale_portal.entity.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry , Long> {
}
