abstract class Pizza {
    void prepare() { System.out.println("Preparing " + getClass().getSimpleName()); }
    void bake() { System.out.println("Baking " + getClass().getSimpleName()); }
    void cut() { System.out.println("Cutting " + getClass().getSimpleName()); }
    void box() { System.out.println("Boxing " + getClass().getSimpleName()); }
}

class NYCheesePizza extends Pizza {}
class ChicagoCheesePizza extends Pizza {}

abstract class PizzaStore {
    abstract Pizza createPizza(String type);

    Pizza orderPizza(String type) {
        Pizza pizza = createPizza(type);
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
        return pizza;
    }
}

class NYPizzaStore extends PizzaStore {
    Pizza createPizza(String type) {
        if (type.equals("cheese")) return new NYCheesePizza();
        return null;
    }
}

class ChicagoPizzaStore extends PizzaStore {
    Pizza createPizza(String type) {
        if (type.equals("cheese")) return new ChicagoCheesePizza();
        return null;
    }
}

public class FactoryMethodDemo {
    public static void main(String[] args) {
        PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();

        nyStore.orderPizza("cheese");
        chicagoStore.orderPizza("cheese");
    }
}
