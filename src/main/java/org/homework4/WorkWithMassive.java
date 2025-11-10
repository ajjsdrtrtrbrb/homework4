package org.homework4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WorkWithMassive {
    public void analyzwMassive(double[] massive, double varForComparing) {
        for (int i = 0; i < massive.length; i++) {
            if (massive[i] < varForComparing)
                System.out.println(massive[i] + " Value is less than " + varForComparing);
            else if (massive[i] == varForComparing)
                System.out.println(massive[i] + " Value is equal" + varForComparing);
            else
                System.out.println(massive[i] + " Value is more than" + varForComparing);
            if (massive[i] > 0 && massive[i] < varForComparing)
                System.out.println(massive[i] + " - знаходиться між 0 та " + varForComparing);
        }
    }

    public void analyzwMassive2(double[] massive, double varForComparing) {
        for (double value : massive) {
            String output = value < varForComparing
                    ? value + " Value is less than " + varForComparing
                    : value > varForComparing
                    ? value + " Value is more than " + varForComparing
                    : value + " Value is equal " + varForComparing;

            System.out.println(output);

            if (value > 0 && value < varForComparing)
                System.out.println(value + " - знаходиться між 0 та " + varForComparing);
        }
    }

    public Map<String, List<Double>> analyzwMassiveAndGroupBy(double[] massivedouble, double varForComparing) {
        Map<String, List<Double>> map = new HashMap<>();
        String string1 = " Values is less than " + varForComparing;
        String string2 = " Values isequal " + varForComparing;
        String string3 = " Values is more than " + varForComparing;
        String string4 = " знаходиться між 0 та " + varForComparing;
        List<Double> lessList = Arrays.stream(massivedouble).filter(e -> e < varForComparing).boxed().collect(Collectors.toList());
        map.put(string1, lessList);
        List<Double> moreList = Arrays.stream(massivedouble).filter(e -> e > varForComparing).boxed().collect(Collectors.toList());
        map.put(string3, moreList);
        List<Double> equalList = Arrays.stream(massivedouble).filter(e -> e == varForComparing).boxed().collect(Collectors.toList());
        map.put(string2, equalList);
        List<Double> betweenList = Arrays.stream(massivedouble).filter(e -> {
            return e > 0 && e < varForComparing;
        }).boxed().collect(Collectors.toList());
        map.put(string4, betweenList);
        return map;

    }
}
