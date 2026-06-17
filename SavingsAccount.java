/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.linkedstsck;

/**
 *
 * @author user
 */
public class NodeItem {
    public long elementValue;
    public NodeItem nextItem;

    public NodeItem(long val) {
        elementValue = val;
    }

    public void showItem() {
        System.out.print(elementValue + " ");
    }
}