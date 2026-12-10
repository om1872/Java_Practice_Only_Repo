package patterns.decorator;

import patterns.decorator.impl.BaseComponent;
import patterns.decorator.impl.DecoratorGold;
import patterns.decorator.impl.DecoratorPlatinum;

public class DecoratorPattern {
    public static void main(String[] args) {
        String properties;

        // Base component
        IComponent baseComponent = new BaseComponent();
        properties = baseComponent.getProperties();
        System.out.println(properties);

        // Base component with gold
        IComponent baseComponentWithGold = new DecoratorGold(baseComponent);
        properties = baseComponentWithGold.getProperties();
        System.out.println(properties);

        // Base component with platinum
        IComponent baseComponentWithPlatinum = new DecoratorPlatinum(baseComponent);
        properties = baseComponentWithPlatinum.getProperties();
        System.out.println(properties);

        // Base component with gold and platinum
        IComponent baseComponentWithGoldAndPlatinum = new DecoratorPlatinum(baseComponentWithGold);
        properties = baseComponentWithGoldAndPlatinum.getProperties();
        System.out.println(properties);
    }
}
