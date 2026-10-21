package org.example.qnnutyanproekt_spring_xaxer.controllers;

import org.example.qnnutyanproekt_spring_xaxer.models.Game2;
import org.example.qnnutyanproekt_spring_xaxer.models.Hangman;
import org.example.qnnutyanproekt_spring_xaxer.repo.Game2Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class Game2Controller {
    @Autowired
    Game2Repo game2Repo;
    Game2 gamer = new Game2();
    Hangman hangman = new Hangman();


    @GetMapping("/game2Form")
    public String game2(Model model) {
        List<Game2> myList = game2Repo.findAll();
        model.addAttribute("gamers", myList);
        model.addAttribute("start", false);
        model.addAttribute("restart", false);
        return "hangman";
    }


    @GetMapping("/addForm")
    public String addGamerForm() {
        return "game2Login";
    }

    @PostMapping("/addGamer")
    public String addGamer(@RequestParam String login, @RequestParam String password, Model model) {
        List<Game2> gamers = game2Repo.findByLogin(login);
        if (!gamers.isEmpty()) {
            model.addAttribute("gamer", gamer);
            return "hangman";
        } else {
            gamer = new Game2(login, password, 0);
            game2Repo.save(gamer);
        }
        model.addAttribute("start",false);
        model.addAttribute("restart",false);
            return "hangman";
    }


    @PostMapping("/hangmanForm")
    public String hangmanForm(Model model) {

        hangman = new Hangman();

        model.addAttribute("hangman", hangman.getHiddenWord());
        model.addAttribute("lives", hangman.getLives());
        model.addAttribute("start", true);
        model.addAttribute("restart", false);

        return "hangman";
    }

//    @PostMapping("/hangman")
//    public String hangman(@RequestParam String word, Model model){
//        model.addAttribute("hang",hangman.ifMatch(word));
//        return "hangman";
//    }

    @PostMapping("/hangman")
    public String hangman(@RequestParam String word, Model model) {

        model.addAttribute("hang", hangman.ifMatch(word));
        if (hangman.isGameOver()
                && hangman.getWord().equalsIgnoreCase(String.valueOf(hangman.getHiddenChar()))) {

            gamer.setWinCount(gamer.getWinCount() + 1);
            game2Repo.save(gamer);
        }
        model.addAttribute("hangman", hangman.getHiddenWord());
        model.addAttribute("lives", hangman.getLives());
        model.addAttribute("start", true);
        model.addAttribute("restart",hangman.isGameOver());

        return "hangman";
    }

    @PostMapping("/restart")
    public String restart(Model model) {
        hangman = new Hangman();

        model.addAttribute("hangman", hangman.getHiddenWord());
        model.addAttribute("lives", hangman.getLives());
        model.addAttribute("start", true);
        model.addAttribute("restart", false);

        return "hangman";
    }

}
