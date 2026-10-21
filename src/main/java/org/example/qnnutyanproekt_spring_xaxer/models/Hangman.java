package org.example.qnnutyanproekt_spring_xaxer.models;

import org.example.qnnutyanproekt_spring_xaxer.repo.Game2Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;

public class Hangman {
    private String[] words = {"Spring", "Java", "Python", "Framework", "Bootstrap", "Kotlin", "Computer"};
    private String word = words[(int) (Math.random() * words.length)];
    private char[] wordChar = word.toCharArray();
    //    private String hidden = "";
    char[] hiddenChar;
    private int lives = 5;
    Game2 gamer = new Game2();


    public Hangman() {
        hiddenChar = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            hiddenChar[i] += '_';
        }
    }

    public String ifMatch(String userText) {
        String s = "";
        boolean t = false;

        userText = userText.toLowerCase();

        if (userText.length() == 1) {
            char letter = userText.charAt(0);

            for (int i = 0; i < wordChar.length; i++) {
                if (Character.toLowerCase(wordChar[i]) == letter) {
                    hiddenChar[i] = wordChar[i];
                    t = true;
                }
            }

            if (!t) {
                lives--;
                if (lives == 0) {
                    s += "Partveciq, bary '" + word + "' - er";
                }
            }

            if (String.valueOf(hiddenChar).equalsIgnoreCase(word)) {
                gamer.setWinCount(gamer.getWinCount() + 1);
                s += "Bary gushakvac e!!";
            }

        } else {

            if (userText.equalsIgnoreCase(word)) {

                for (int i = 0; i < wordChar.length; i++) {
                    hiddenChar[i] = wordChar[i];
                }

                gamer.setWinCount(gamer.getWinCount() + 1);
                s += "Bary gushakvac e!!";

            } else {

                lives--;

                if (lives == 0) {
                    s += "Partveciq, bary '" + word + "' - er";
                }
            }
        }

        return s;
    }

   public boolean isGameOver(){
       return word.equalsIgnoreCase(String.valueOf(hiddenChar)) || lives==0;
   }


    public String getHiddenWord() {
        String s = "";

        for (char c : hiddenChar) {
            s += c + " ";
        }

        return s;
    }


    public Game2 getGamer() {
        return gamer;
    }

    public void setGamer(Game2 game2) {
        this.gamer = game2;
    }

    public String[] getWords() {
        return words;
    }

    public void setWords(String[] words) {
        this.words = words;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public char[] getWordChar() {
        return wordChar;
    }

    public void setWordChar(char[] wordChar) {
        this.wordChar = wordChar;
    }

//    public String getHidden() {
//        return hidden;
//    }
//
//    public void setHidden(String hidden) {
//        this.hidden = hidden;
//    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public char[] getHiddenChar() {
        return hiddenChar;
    }

    public void setHiddenChar(char[] hiddenChar) {
        this.hiddenChar = hiddenChar;
    }


}
