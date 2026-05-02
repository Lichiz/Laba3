package org.example.output;

public abstract class SumDecorator implements Sum {
    private final Sum wrapper;

    public SumDecorator(Sum sum) {
        this.wrapper = sum;
    }

    @Override
    public String printToString() {
        return wrapper.printToString();
    }
}