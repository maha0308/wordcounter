package com.example;

import java.io.*;
import java.util.*;

public class App {

    public static void main(String[] args) throws Exception {
        File file = new File("data.txt");
        Scanner sc = new Scanner(file);

        int count = 0;
        while (sc.hasNext()) {
            sc.next();
            count++;
        }

        System.out.println("Total words: " + count);
    }
}
