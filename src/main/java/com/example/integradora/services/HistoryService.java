package com.example.integradora.services;

import com.example.integradora.models.HistoryAction;
import com.example.integradora.structures.ArrayStack;
import org.springframework.stereotype.Service;

@Service
public class HistoryService {

    private ArrayStack<HistoryAction> stack = new ArrayStack<>(100);//aqui si con mucha
    //crema la tostada porque puede llevar mucho giso

    public void push(HistoryAction action) {
        stack.push(action);
    }

    public HistoryAction pop() {
        return stack.pop();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    // para get/history
    public HistoryAction[] getAll() {
        Object[] raw = stack.toArray();
        HistoryAction[] result = new HistoryAction[raw.length];
        for (int i = 0; i < raw.length; i++) {
            result[i] = (HistoryAction) raw[i];
        }
        return result;
    }

    public int size() {
        return stack.size();
    }
}
