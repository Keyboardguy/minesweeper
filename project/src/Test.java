class newExcep extends Exception {
    public newExcep(String errorMessage) {
        super(errorMessage);
    }
}

public class Test {
    public static void main() throws newExcep {
        throw new newExcep("failure");
    }
}
