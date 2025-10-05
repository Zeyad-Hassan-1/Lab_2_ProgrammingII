/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2;

import java.util.SortedSet;
import java.util.TreeSet;

/**
 *
 * @author zeyad
 */
public class CustomSet {

    private int size;
    private SortedSet<Integer> data;

    public CustomSet(String dataLine) {
        String[] dataArray = dataLine.replace(" ", "").split(",");
        this.size = dataArray.length;
        this.data = new TreeSet<>();
        for (int i = 0; i < this.size; i++) {
            data.add(Integer.valueOf(dataArray[i]));
        }
    }

    public boolean contains(int num) {
        return this.data.contains(num);
    }

    public CustomSet union(CustomSet set) {
        String set1 = this.data.toString().replace("[", "").replace("]", "");
        String set2 = set.getData().toString().replace("[", "").replace("]", "");
        return new CustomSet(set1 + "," +  set2);
    }

    public SortedSet<Integer> getData() {
        return data;
    }

    public int getSize() {
        return size;
    }

    public void setData(SortedSet<Integer> data) {
        this.data = data;
    }

    public void setSize(int size) {
        this.size = size;
    }

}
