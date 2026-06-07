package com.beykent.kutuphane.controller;

import com.beykent.kutuphane.entity.Kitap;
import com.beykent.kutuphane.service.KitapService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CONTROLLER katmanı — Kitap HTTP isteklerini karşılar
 *
 * @Controller      : MVC Controller; metotlar View adı döndürür
 * @RequestMapping  : Tüm metotlar için temel URL yolunu belirler
 * @RequiredArgsConstructor : KitapService'i constructor ile enjekte eder (DI)
 *
 * GET  /kitaplar        → Liste sayfası
 * GET  /kitaplar/yeni   → Yeni kitap formu
 * POST /kitaplar/kaydet → Formu işle ve kaydet
 * GET  /kitaplar/{id}/duzenle → Düzenleme formu
 * POST /kitaplar/{id}/guncelle → Güncelle
 * GET  /kitaplar/{id}/sil → Sil
 */
@Controller
@RequestMapping("/kitaplar")
@RequiredArgsConstructor
public class KitapController {

    private final KitapService kitapService; // Constructor DI

    /** Kitap listesi + arama */
    @GetMapping
    public String liste(@RequestParam(required = false) String arama, Model model) {
        var kitaplar = (arama != null && !arama.isBlank())
                ? kitapService.ara(arama)
                : kitapService.tumKitaplariGetir();

        model.addAttribute("kitaplar", kitaplar);
        model.addAttribute("arama", arama);
        model.addAttribute("toplamKitap", kitapService.toplamKitapSayisi());
        model.addAttribute("oduncVerilen", kitapService.oduncVerilenSayisi());
        return "kitap/liste";
    }

    /** Yeni kitap formu */
    @GetMapping("/yeni")
    public String yeniForm(Model model) {
        model.addAttribute("kitap", new Kitap());
        model.addAttribute("baslik", "Yeni Kitap Ekle");
        return "kitap/form";
    }

    /** Düzenleme formu */
    @GetMapping("/{id}/duzenle")
    public String duzenleForm(@PathVariable Long id, Model model) {
        Kitap kitap = kitapService.idIleGetir(id)
                .orElseThrow(() -> new IllegalArgumentException("Kitap bulunamadı: " + id));
        model.addAttribute("kitap", kitap);
        model.addAttribute("baslik", "Kitap Düzenle");
        return "kitap/form";
    }

    /** Kaydet (Yeni veya güncelle) */
    @PostMapping("/kaydet")
    public String kaydet(@Valid @ModelAttribute Kitap kitap,
                         BindingResult result,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "kitap/form";
        }
        kitapService.kaydet(kitap);
        redirect.addFlashAttribute("basari", "Kitap başarıyla kaydedildi!");
        return "redirect:/kitaplar";
    }

    /** Sil */
    @GetMapping("/{id}/sil")
    public String sil(@PathVariable Long id, RedirectAttributes redirect) {
        kitapService.sil(id);
        redirect.addFlashAttribute("basari", "Kitap silindi.");
        return "redirect:/kitaplar";
    }
}
