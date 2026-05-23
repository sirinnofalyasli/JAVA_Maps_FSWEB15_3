package org.example;


import org.example.entity.Employee;

import java.util.*;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        List <Employee> calisanlar = new LinkedList<>();
        calisanlar.add(new Employee(1, "Sevim", "Kaya"));
        calisanlar.add(new Employee(2, "Veli", "Karan"));
        calisanlar.add(new Employee(3, "Zeynep", "Kara"));
        calisanlar.add(new Employee(4, "Giray", "Karam"));
        calisanlar.add(new Employee(4, "Giray", "Kar"));

        List <Employee> tekrarlar = findDuplicates(calisanlar);
        System.out.println("Tekrar eden isimler: " + tekrarlar);
    }

    public static List<Employee> findDuplicates(List<Employee> items){
        Set<Integer> seen = new HashSet<>();
        List<Employee> duplicates = new LinkedList<>();

        for(Employee calisan : items){
            if (calisan == null) continue;
            if(!seen.add(calisan.getId())){
                duplicates.add(calisan);
            }
        }
        return duplicates;
    }

    public static Map<Integer, Employee> findUniques(List<Employee> items){

        Map<Integer, Employee> tekrarEdenler = new HashMap<>();

        for(Employee calisan : items){
            if (calisan == null) continue;
            tekrarEdenler.put(calisan.getId(), calisan);
        }

        return tekrarEdenler;
    }

    public static List<Employee> removeDuplicates(List<Employee> items){
        Map<Integer, Integer> tekrarSayilari = new HashMap<>();

        for (Employee calisan : items) {
            if (calisan == null) continue;
            tekrarSayilari.put(
                    calisan.getId(),
                    tekrarSayilari.getOrDefault(calisan.getId(), 0) + 1);
        }

        List<Employee> uniqueList = new LinkedList<>();

        for (Employee calisan : items) {
            if (calisan == null) continue;
            if (tekrarSayilari.get(calisan.getId()) == 1) {
                uniqueList.add(calisan);
            }
        }
        return uniqueList;
    }
}

