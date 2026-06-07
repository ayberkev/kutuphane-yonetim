package com.beykent.kutuphane.controller;

import com.beykent.kutuphane.entity.Uye;
import com.beykent.kutuphane.service.UyeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CONTROLLER katmanı — Üye HTTP isteklerini karşılar
 */
@Controller
@RequestMapping("/uyeler")
@RequiredArgsConstructor
public class UyeController {

    private final UyeService uyeService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("uyeler", uyeService.tumUyeleriGetir());
        model.addAttribute("toplamUye", uyeService.toplamUyeSayisi());
        return "uye/liste";
    }

    @GetMapping("/yeni")
    public String yeniForm(Model model) {
        model.addAttribute("uye", new Uye());
        model.addAttribute("baslik", "Yeni Üye Kaydı");
        return "uye/form";
    }

    @GetMapping("/{id}/duzenle")
    public String duzenleForm(@PathVariable Long id, Model model) {
        Uye uye = uyeService.idIleGetir(id)
                .orElseThrow(() -> new IllegalArgumentException("Üye bulunamadı: " + id));
        model.addAttribute("uye", uye);
        model.addAttribute("baslik", "Üye Düzenle");
        return "uye/form";
    }

    @PostMapping("/kaydet")
    public String kaydet(@Valid @ModelAttribute Uye uye,
                         BindingResult result,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "uye/form";
        }
        try {
            uyeService.kaydet(uye);
            redirect.addFlashAttribute("basari", "Üye başarıyla kaydedildi!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("hata", e.getMessage());
        }
        return "redirect:/uyeler";
    }

    @GetMapping("/{id}/sil")
    public String sil(@PathVariable Long id, RedirectAttributes redirect) {
        uyeService.sil(id);
        redirect.addFlashAttribute("basari", "Üye silindi.");
        return "redirect:/uyeler";
    }
}
