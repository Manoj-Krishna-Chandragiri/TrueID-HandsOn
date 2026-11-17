package com.trueId.training.day03;

import com.trueId.training.shared.EmployeeRecord;
import com.trueId.training.shared.SampleEmployees;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class GenericBoundsDemo {
    public static void main(String[] args) {
        List<EmployeeRecord> employees=SampleEmployees.create();
        List<EmployeeRecord> destination=new ArrayList<>();
        copyEmployees(employees,destination);

        Queue<EmployeeRecord> queue=new ArrayDeque<>(destination);
        Map<Integer,EmployeeRecord> concurrentEmployees=new ConcurrentHashMap<>();
        queue.forEach(employee -> concurrentEmployees.put(employee.id(),employee));

        System.out.println("Copied: "+destination.size());
        System.out.println("Concurrent map: "+concurrentEmployees.size());
        System.out.println("Immutable names: "+employees.stream().map(EmployeeRecord::name).toList());
    }

    private static <T> void copyEmployees(List<? extends T> source,List<? super T> target) {
        target.addAll(source);
    }
}
