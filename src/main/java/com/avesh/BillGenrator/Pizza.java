package com.avesh.BillGenrator;

import jakarta.persistence.*;

@Entity
public class Pizza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int price;
    private boolean veg;  // Boolean se boolean kiya
    private int basePizzaPrice;
    private boolean isExtraCheeseAdded = false;  // Boolean se boolean kiya
    private boolean isExtraToppingAdded = false;  // Boolean se boolean kiya
    private boolean isOptedForTakeAway = false;  // Boolean se boolean kiya

    public Pizza() {}

    public Pizza(boolean veg) {  // Boolean se boolean kiya
        this.veg = veg;
        this.price = this.veg ? 300 : 400;
        this.basePizzaPrice = this.price;
    }

    public void addExtraCheese() {
        this.isExtraCheeseAdded = true;
        this.price += 100;
    }

    public void addExtraTopping() {
        this.isExtraToppingAdded = true;
        this.price += 150;
    }

    public void takeaway() {
        this.isOptedForTakeAway = true;
        this.price += 20;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }
    public boolean isVeg() { return veg; }  // getVeg() se isVeg() kiya
    public void setVeg(boolean veg) { this.veg = veg; }
    public int getBasePizzaPrice() { return basePizzaPrice; }
    public void setBasePizzaPrice(int basePizzaPrice) { this.basePizzaPrice = basePizzaPrice; }
    public boolean isExtraCheeseAdded() { return isExtraCheeseAdded; }  // getIsExtraCheeseAdded() se isExtraCheeseAdded() kiya
    public void setExtraCheeseAdded(boolean extraCheeseAdded) { isExtraCheeseAdded = extraCheeseAdded; }
    public boolean isExtraToppingAdded() { return isExtraToppingAdded; }
    public void setExtraToppingAdded(boolean extraToppingAdded) { isExtraToppingAdded = extraToppingAdded; }
    public boolean isOptedForTakeAway() { return isOptedForTakeAway; }
    public void setOptedForTakeAway(boolean optedForTakeAway) { isOptedForTakeAway = optedForTakeAway; }
}