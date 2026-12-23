class CheckTrains {
    public static void main(String[] args) {
        Desk d = new Desk();
        Action a = new Trains();

        assert a.run(d, "101", "").contains("Mysuru");

        // Additional test: verify that train list is not empty
        assert !a.run(d, "101", "").isEmpty();

        System.out.println("PASS");
    }
}