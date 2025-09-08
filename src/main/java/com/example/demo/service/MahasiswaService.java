package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Mahasiswa;
import com.example.demo.repository.MahasiswaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MahasiswaService {

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    public List<Mahasiswa> getAllMahasiswa() {
        return mahasiswaRepository.findAll();
    }

    public Mahasiswa getMahasiswaByNim(String nim) {
        return mahasiswaRepository.findById(nim)
                .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa dengan NIM " + nim + " tidak ditemukan"));
    }

    public Mahasiswa saveMahasiswa(Mahasiswa mahasiswa) {
        return mahasiswaRepository.save(mahasiswa);
    }

    public void deleteMahasiswaByNim(String nim) {
        Mahasiswa mahasiswa = getMahasiswaByNim(nim);
        mahasiswaRepository.delete(mahasiswa);
    }

    public List<Mahasiswa> searchMahasiswa(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return mahasiswaRepository.findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(keyword, keyword);
        }
        return mahasiswaRepository.findAll();
    }

    // Method baru untuk mengecek apakah NIM sudah ada
    public boolean nimExists(String nim) {
        return mahasiswaRepository.existsById(nim);
    }
}

