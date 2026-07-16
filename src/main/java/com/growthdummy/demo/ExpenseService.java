package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Expense> items = new ArrayList<>();
    private long seq = 0;

    public List<Expense> findAll() {
        return items;
    }

    public Expense create(String name) {
        Expense item = new Expense(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Expense item) {
        System.out.println("created expense " + item.getId());
    }
}
