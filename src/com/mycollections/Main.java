/**
 * Java program to use ArrayList class.
 */

package com.mycollections;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating list.
        List<String> myList = new ArrayList<>();

        // Adding elements to the list.
        myList.add("Longsleeve");
        myList.add(1, "Jeans");
        myList.add(2, "Pullover");
        myList.add("Jacket");
        myList.add("Beany");

        // Removing element with value 'Beany'.
        myList.removeIf(s -> s.equals("Beany"));

        // Printing mzList to console.
        System.out.println(myList);
    }
}