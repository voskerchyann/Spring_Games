package org.example.qnnutyanproekt_spring_xaxer.models;

public class Game1 {

    int number = (int) (1000 + Math.random() * 9000);
    int count = 0;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String Guess(int userNum) {
        int a = number / 1000 % 10;
        int b = number / 100 % 10;
        int c = number / 10 % 10;
        int d = number % 10;

        int ua = userNum / 1000 % 10;
        int ub = userNum / 100 % 10;
        int uc = userNum / 10 % 10;
        int ud = userNum % 10;

        String result = "";
        int count = 0;
        if (ua == a) {
            count++;
        }
        if (ub == b) {
            count++;
        }
        if (uc == c) {
            count++;
        }
        if (ud == d) {
            count++;
        }

        if (count == 4) {
            result += "YES YOU WIN!!";
        } else {
            result += count + " correct ";

        }

        return result;
    }

    public void countMore5(int userEnter) {
        count++;
    }
}
