package com.droidbattle;

import com.droidbattle.utils.ScannerUtil;

public class Main {
    public static void main(String[] args) {
        ConsoleMenu menu = new ConsoleMenu();
        menu.start();
        ScannerUtil.closeScanner(); // Закриття сканера в кінці
    }
}