package patterns.decorator.impl;

import patterns.decorator.IComponent;

public class DecoratorGold implements IComponent {
    IComponent component;

    public DecoratorGold(IComponent component) {
        this.component = component;
    }

    @Override
    public String getProperties() {
        return component.getProperties() + ", gold";
    }
}
