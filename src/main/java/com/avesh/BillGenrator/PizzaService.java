package com.avesh.BillGenrator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PizzaService {

    @Autowired
    private PizzaRepository pizzaRepository;

    public Pizza generateAndSaveBill(boolean veg, boolean cheese, boolean topping, boolean takeaway) {
        Pizza pizza = new Pizza(veg);
        if(cheese) pizza.addExtraCheese();
        if(topping) pizza.addExtraTopping();
        if(takeaway) pizza.takeaway();
        return pizzaRepository.save(pizza);
    }

    public List<Pizza> getAllBills() {
        return pizzaRepository.findAll();
    }

    public Pizza getBillById(Long id) {
        return pizzaRepository.findById(id).orElse(null);
    }

    public void deleteBill(Long id) {
        pizzaRepository.deleteById(id);
    }
}