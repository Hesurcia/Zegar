package org.example;

public class Main {

    public static String convertTime(String time) {
        String[] t = time.split(":");

        int h = Integer.parseInt(t[0]);
        int m = Integer.parseInt(t[1]);
        int s = Integer.parseInt(t[2]);

        String result = "";

        if (s % 2 == 0) {
            result += "Y ";
        } else {
            result += "O ";
        }

        result += makeRow(h / 5, 4, 'R') + " ";
        result += makeRow(h % 5, 4, 'R') + " ";
        result += makeMinutes(m / 5) + " ";
        result += makeRow(m % 5, 4, 'Y');

        return result;
    }

    public static String makeRow(int on, int size, char c) {
        String r = "";
        for (int i = 0; i < size; i++) {
            if (i < on) {
                r += c;
            } else {
                r += "O";
            }
        }
        return r;
    }

    public static String makeMinutes(int on) {
        String r = "";
        for (int i = 1; i <= 11; i++) {
            if (i <= on) {
                if (i % 3 == 0) {
                    r += "R";
                } else {
                    r += "Y";
                }
            } else {
                r += "O";
            }
        }
        return r;
    }

    public static void main(String[] args) {
        System.out.println(convertTime("00:00:00"));
        System.out.println(convertTime("13:17:01"));
        System.out.println(convertTime("23:59:59"));
        System.out.println(convertTime("24:00:00"));
    }
}
