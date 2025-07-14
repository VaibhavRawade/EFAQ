package com.eFaq;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class YearListGenerator {

    public static List<Integer> getYearList() {
        List<Integer> years = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);  // Get current year
        for (int year = 1950; year <= currentYear; year++) {
            years.add(year);
        }
        return years;
    }

    public static void main(String[] args) {
        List<Integer> yearList = getYearList();
        System.out.println(yearList);
    }
}
