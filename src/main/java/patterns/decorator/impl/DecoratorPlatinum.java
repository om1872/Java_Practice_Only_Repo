package patterns.decorator.impl;

import patterns.decorator.IComponent;

public class DecoratorPlatinum implements IComponent {
    IComponent component;

    public DecoratorPlatinum(IComponent component) {
        this.component = component;
    }

    @Override
    public String getProperties() {
        return component.getProperties() + ", platinum";
    }
}
