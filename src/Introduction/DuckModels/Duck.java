package Introduction.DuckModels;

import Introduction.DuckBehaviors.FlyBehavior;
import Introduction.DuckBehaviors.QuackBehavior;

public abstract class Duck {

    FlyBehavior flyBehavior;

    QuackBehavior quackBehavior;

    public Duck(){}

    public abstract void display();

    public void swim(){
        System.out.println("I am swimming , because all duck can swim!!!");
    }

    public void performFly(){
        flyBehavior.fly();
    }

    public void performQuack(){
        quackBehavior.quack();
    }
}
