package patterns.decorator.impl;

import patterns.decorator.IComponent;

public class BaseComponent implements IComponent {
    public String getProperties() {
           return "basic";
    }
}
