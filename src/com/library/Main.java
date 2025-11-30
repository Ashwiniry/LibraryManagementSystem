package com.library;
import com.library.models.services.Library;

import com.library.models.services.ui.ConsoleUI;



public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        ConsoleUI ui = new ConsoleUI(library);
        ui.start();
    }
}
