/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.linkedstsck;

/**
 *
 * @author user
 */
public class StackContainer {
    private NodeList elementsList;

    public StackContainer() {
        elementsList = new NodeList();
    }

    public void insertValue(long number) {
        elementsList.addFirstNode(number);
    }

    public long extractValue() {
        return elementsList.removeFirstNode();
    }

    public boolean hasNoData() {
        return elementsList.checkEmpty();
    }

    public void printStack() {
        System.out.print("Stack (top --> bottom): ");
        elementsList.printListData();
    }
}