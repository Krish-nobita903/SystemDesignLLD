package Introduction.DuckModels;

import Introduction.DuckBehaviorImplementations.FlyImplementations.FlyNoWay;
import Introduction.DuckBehaviorImplementations.QuackImplementations.Squeak;
import Introduction.DuckBehaviors.FlyBehavior;
import Introduction.DuckBehaviors.QuackBehavior;

public class RubberDuck extends Duck {

    public RubberDuck(){
        quackBehavior = new Squeak();
        flyBehavior = new FlyNoWay();
    }

    public void display(){
        System.out.println("I am a Rubber duck!!!!!");
    }
}
