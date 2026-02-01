package Introduction.DuckBehaviorImplementations.QuackImplementations;

import Introduction.DuckBehaviors.QuackBehavior;

public class MuteQuack implements QuackBehavior {
    public void quack(){
        System.out.println("Sorry !! The duck is quiet");
    }
}
