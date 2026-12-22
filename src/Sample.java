package sample;

public class Sample {

    public int first(int a) {
        int total = a;
        total += 1;
        total += 2;
        total += 3;
        return total;
    }

    public int filler1() {
        return 1;
    }

    public int filler2() {
        return 2;
    }

    public int filler3() {
        return 3;
    }

    private int added;

    public int last(int b) {
        int result = b;
        result *= 2;
        result *= 3;
        result *= 4;
        result *= 5;
        result *= 6;
        result *= 7;
        result *= 8;
        return result;
    }
}
