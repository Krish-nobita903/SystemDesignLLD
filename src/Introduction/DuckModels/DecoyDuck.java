package Introduction.DuckModels;

import Introduction.DuckBehaviorImplementations.FlyImplementations.FlyNoWay;
import Introduction.DuckBehaviorImplementations.QuackImplementations.MuteQuack;
import Introduction.DuckBehaviors.FlyBehavior;
import Introduction.DuckBehaviors.QuackBehavior;

public class DecoyDuck extends Duck{

    public DecoyDuck(){
        quackBehavior = new MuteQuack();
        flyBehavior = new FlyNoWay();
    }

    public void display(){
        System.out.println("I am a Decoy duck!!!!!");
    }
}
