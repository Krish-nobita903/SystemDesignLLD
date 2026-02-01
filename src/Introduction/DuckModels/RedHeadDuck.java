package Introduction.DuckModels;

import Introduction.DuckBehaviorImplementations.FlyImplementations.FlyWithWings;
import Introduction.DuckBehaviorImplementations.QuackImplementations.Quack;
import Introduction.DuckBehaviors.FlyBehavior;
import Introduction.DuckBehaviors.QuackBehavior;

public class RedHeadDuck extends Duck{

    public RedHeadDuck(){
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }

    public void display(){
        System.out.println("I am a Red Head duck!!!!!");
    }
}
