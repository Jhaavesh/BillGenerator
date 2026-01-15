package com.avesh.BillGenrator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pizza")
public class PizzaController {

    @Autowired
    private PizzaService pizzaService;

    @PostMapping("/generate")
    public Pizza generateBill(@RequestParam boolean veg,
                              @RequestParam boolean cheese,
                              @RequestParam boolean topping,
                              @RequestParam boolean takeaway) {
        return pizzaService.generateAndSaveBill(veg, cheese, topping, takeaway);
    }

    @GetMapping("/all")
    public List<Pizza> getAll() {
        return pizzaService.getAllBills();
    }

    @GetMapping("/{id}")
    public Pizza getById(@PathVariable Long id) {
        return pizzaService.getBillById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        pizzaService.deleteBill(id);
        return "Bill with ID " + id + " has been deleted.";
    }
}