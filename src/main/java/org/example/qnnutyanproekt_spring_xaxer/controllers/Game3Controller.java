package org.example.qnnutyanproekt_spring_xaxer.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Game3Controller {
    private String[] choices = {"qar", "mkrat", "tuxt"};

    @GetMapping("/playForm")
    public String form() {
        return "game3";
    }


    @PostMapping("/play")
    public String play(@RequestParam String userMove, Model model) {
        String compRandom = choices[(int) (Math.random() * 3)];

        String result = "";

        if (userMove.equalsIgnoreCase(compRandom)) {
            result += "Voch voqi!!";
        } else if (userMove.equals("qar") && compRandom.equals("mkrat") ||
                userMove.equals("mkrat") && compRandom.equals("tuxt") ||
                userMove.equals("tuxt") && compRandom.equals("qar")) {

            result += "Duq haxteciq!";

        } else if (userMove.equals("qar") && compRandom.equals("tuxt") ||
                userMove.equals("mkrat") && compRandom.equals("qar") ||
                userMove.equals("tuxt") && compRandom.equals("mkrat")) {

            result += "Duq partveciq";
        }

        model.addAttribute("userMove", userMove);
        model.addAttribute("comp", compRandom);
        model.addAttribute("result", result);
        return "game3";
    }

}
