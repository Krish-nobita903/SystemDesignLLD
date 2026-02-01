package Introduction.DuckModels;

import Introduction.DuckBehaviorImplementations.FlyImplementations.FlyWithWings;
import Introduction.DuckBehaviorImplementations.QuackImplementations.Quack;
import Introduction.DuckBehaviors.FlyBehavior;
import Introduction.DuckBehaviors.QuackBehavior;

public class MallardDuck extends Duck {

    public MallardDuck(){
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }

    public void display(){
        System.out.println("I am a Mallard duck!!!!!");
    }

}
