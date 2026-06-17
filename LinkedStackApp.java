/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstlist;

/**
 *
 * @author user
 */
public class SingleChain {
    private ChainElement startElement; // Посилання на перший елемент

    public SingleChain() {
        startElement = null;
    }

    public boolean checkIfEmpty() {
        return (startElement == null);
    }

    public void addStart(long numericValue) {
        ChainElement createdElement = new ChainElement(numericValue);
        createdElement.nextLink = startElement;
        startElement = createdElement;
    }

    public long removeStart() {
        long storedValue = startElement.elementData;
        startElement = startElement.nextLink;
        return storedValue;
    }

    public void showChain() {
        System.out.print("Список (з першого до останнього): ");
        ChainElement activeElement = startElement;
        while (activeElement != null) {
            activeElement.printElement();
            activeElement = activeElement.nextLink;
        }
        System.out.println();
    }
}