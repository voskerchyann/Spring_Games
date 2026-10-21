package org.example.qnnutyanproekt_spring_xaxer.controllers;

import org.example.qnnutyanproekt_spring_xaxer.models.Game1;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Game1Controller {

    @GetMapping("/game1Form")
    public String game1Form() {
        return "game1";
    }

    Game1 game1 = new Game1();

    @GetMapping("/game1")
    public String game1(@RequestParam int num, Model model) {
        game1.countMore5(num);
        model.addAttribute("userNum", num);
        model.addAttribute("result", game1.Guess(num));
        model.addAttribute("number", game1.getNumber());
        model.addAttribute("count", game1.getCount());

        return "game1";
    }

}
