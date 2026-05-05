package com.example.offdaytravel.repository;
import com.example.offdaytravel.entity.workday.Workday;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkdayRepository extends JpaRepository<Workday, String> {
}