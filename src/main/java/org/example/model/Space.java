package org.example.model;

public class Space {
    private Integer actual;
    private final int expected;
    private final boolean fixed;


    public Space(int expected, boolean fixed) {
        this.expected = expected;
        this.fixed = fixed;
        if(this.fixed){
            this.actual = this.expected;
        }
    }

    public void clearSpace(){
        setActual(null);
    }


    public Integer getActual() {
        return actual;
    }

    public void setActual(Integer actual) {
        if (this.fixed) return;
        this.actual = actual;
    }

    public boolean isFixed() {
        return fixed;
    }

    public int getExpected() {
        return expected;
    }
}
