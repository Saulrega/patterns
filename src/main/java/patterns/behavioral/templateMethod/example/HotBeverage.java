package patterns.behavioral.templateMethod.example;

public abstract class HotBeverage {

    public void prepare(){
        this.boilWater();
        this.addMainIngredient();
        this.pourIntoCup();
        this.addCondiments();
    }

    private void boilWater(){
        System.out.println("Hirviendo agua..");
    }

    private void pourIntoCup(){
        System.out.println("Sirviendo en la taza");
    }

    protected abstract void addMainIngredient();
    protected abstract void addCondiments();

}
