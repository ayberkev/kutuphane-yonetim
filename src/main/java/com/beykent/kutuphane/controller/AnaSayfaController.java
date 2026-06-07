package com.beykent.kutuphane.controller;

import com.beykent.kutuphane.service.KitapService;
import com.beykent.kutuphane.service.UyeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Ana sayfa ve yönlendirmeler
 */
@Controller
@RequiredArgsConstructor
public class AnaSayfaController {

    private final KitapService kitapService;
    private final UyeService uyeService;

    @GetMapping("/")
    public String anaSayfa(Model model) {
        model.addAttribute("toplamKitap", kitapService.toplamKitapSayisi());
        model.addAttribute("toplamUye", uyeService.toplamUyeSayisi());
        model.addAttribute("oduncVerilen", kitapService.oduncVerilenSayisi());
        return "index";
    }
}
