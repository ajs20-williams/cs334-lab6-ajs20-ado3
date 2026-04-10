/**
 CS 334 - HW 6: Programming Question 2

Answers to questions:

1. 

2.

3.

4.

5. [In code below]

6.

7.

8.

**/

/** Abstract class for all expressions */
abstract class Expr {
    abstract <T> T accept(Visitor<T> v);
}

class Number extends Expr {
    protected int n;

    public Number(int n) { this.n = n; }

    public <T> T accept(Visitor<T> v) {
	    return v.visitNumber(this.n);
    }
}

class Sum extends Expr {
    protected Expr left, right;

    public Sum(Expr left, Expr right) {
        this.left = left;
        this.right = right;
    }

    public <T> T accept(Visitor<T> v) {
	    return v.visitSum(left.accept(v), right.accept(v));
    }
}


/** Abstract class for all visitors */
abstract class Visitor<T> {
    abstract T visitNumber(int n);
    abstract T visitSum(T left, T right);
}

/** Example visitor to convert an Expr to a String */
class ToString extends Visitor<String> {
    public String visitNumber(int n) { 
	    return "" + n;
    }

    public String visitSum(String left, String right) {
	    return "(" + left + " + " + right + ")";
    }
}


public class ExprVisitor {

    static void check(String label, String actual, String expected) {
        if (actual.equals(expected)) {
            System.out.println("PASS: " + label);
        } else {
            System.out.println("FAIL: " + label);
            System.out.println("  Expected: " + expected);
            System.out.println("  Actual:   " + actual);
        }
    }

    public static void main(String args[]) {
        Expr e = new Sum(new Number(3), new Number(2));
        ToString printer = new ToString();
        String stringRep = e.accept(printer);
        System.out.println(stringRep);

        // --- Uncomment these tests as you implement each part ---

        // // Eval visitor
        // Eval ev = new Eval();
        // check("eval number",       "" + new Number(5).accept(ev), "5");
        // check("eval sum",          "" + new Sum(new Number(3), new Number(2)).accept(ev), "5");
        // check("eval subtract",     "" + new Subtract(new Number(10), new Number(3)).accept(ev), "7");
        // check("eval times",        "" + new Times(new Number(4), new Number(5)).accept(ev), "20");
        // check("eval nested",       "" + new Times(new Number(3), new Subtract(new Number(1), new Number(2))).accept(ev), "-3");

        // // ToString with new expression types
        // check("toString subtract", new Subtract(new Number(10), new Number(3)).accept(printer), "(10 - 3)");
        // check("toString times",    new Times(new Number(4), new Number(5)).accept(printer), "(4 * 5)");
        // check("toString nested",   new Times(new Number(3), new Subtract(new Number(1), new Number(2))).accept(printer), "(3 * (1 - 2))");

        // // Compile visitor
        // Compile c = new Compile();
        // check("compile number",    new Number(5).accept(c), "PUSH(5)");
        // check("compile sum",       new Sum(new Number(3), new Number(2)).accept(c), "PUSH(3) PUSH(2) ADD");
        // check("compile subtract",  new Subtract(new Number(10), new Number(3)).accept(c), "PUSH(10) PUSH(3) SUB");
        // check("compile nested",    new Times(new Number(3), new Subtract(new Number(1), new Number(2))).accept(c), "PUSH(3) PUSH(1) PUSH(2) SUB MULT");
    }

}
