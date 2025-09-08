package com.example.demo.controller;

import com.example.demo.model.Mahasiswa;
import com.example.demo.service.MahasiswaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MahasiswaController {

    @Autowired
    private MahasiswaService mahasiswaService;

    @GetMapping("/")
    public String viewHomePage() {
        return "index";
    }

    @GetMapping("/mahasiswa")
    public String listMahasiswa(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        model.addAttribute("listMahasiswa", mahasiswaService.searchMahasiswa(keyword));
        model.addAttribute("keyword", keyword);
        return "list-mahasiswa";
    }

    @GetMapping("/mahasiswa/new")
    public String showNewMahasiswaForm(Model model) {
        Mahasiswa mahasiswa = new Mahasiswa();
        model.addAttribute("mahasiswa", mahasiswa);
        return "add-mahasiswa";
    }

    @PostMapping("/mahasiswa/save")
    public String saveMahasiswa(@Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa, BindingResult bindingResult) {
        // PENAMBAHAN: Cek apakah NIM sudah ada di database
        if (mahasiswaService.nimExists(mahasiswa.getNim())) {
            // Jika ada, tambahkan error ke BindingResult
            bindingResult.rejectValue("nim", "error.mahasiswa", "NIM sudah terdaftar. Silakan gunakan NIM lain.");
        }

        if (bindingResult.hasErrors()) {
            return "add-mahasiswa";
        }
        mahasiswaService.saveMahasiswa(mahasiswa);
        return "redirect:/mahasiswa";
    }

    @GetMapping("/mahasiswa/edit/{nim}")
    public String showEditMahasiswaForm(@PathVariable("nim") String nim, Model model) {
        model.addAttribute("mahasiswa", mahasiswaService.getMahasiswaByNim(nim));
        return "edit-mahasiswa";
    }

    @PostMapping("/mahasiswa/update/{nim}")
    public String updateMahasiswa(@PathVariable("nim") String nim, @Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa,
                                  BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            // NIM tidak bisa diubah, jadi kita set lagi
            mahasiswa.setNim(nim);
            return "edit-mahasiswa";
        }
        mahasiswaService.saveMahasiswa(mahasiswa);
        return "redirect:/mahasiswa";
    }

    @GetMapping("/mahasiswa/delete/{nim}")
    public String deleteMahasiswa(@PathVariable("nim") String nim) {
        mahasiswaService.deleteMahasiswaByNim(nim);
        return "redirect:/mahasiswa";
    }

    @GetMapping("/mahasiswa/view/{nim}")
    public String viewMahasiswa(@PathVariable("nim") String nim, Model model) {
        model.addAttribute("mahasiswa", mahasiswaService.getMahasiswaByNim(nim));
        return "view-mahasiswa";
    }
}

