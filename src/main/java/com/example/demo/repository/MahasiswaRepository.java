package com.example.demo.repository;

import com.example.demo.model.Mahasiswa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MahasiswaRepository extends JpaRepository<Mahasiswa, String> {

    // Custom query untuk pencarian berdasarkan NIM atau Nama
    List<Mahasiswa> findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(String nim, String nama);
}
