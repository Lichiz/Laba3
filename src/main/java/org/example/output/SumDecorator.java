package org.example.output;

public abstract class SumDecorator implements Sum {
    protected Sum wrapper;

    public SumDecorator(Sum sum) {
        this.wrapper = sum;
    }

    @Override
    public String printToString() {
        return wrapper.printToString();
    }
}