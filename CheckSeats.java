class CheckSeats {
    public static void main(String[] args) {
        Desk d = new Desk();
        Action a = new Seats();

        assert a.run(d, "101", "").endsWith("2");
        assert a.run(d, "101", "").contains("Available seats on 101");

        System.out.println("PASS");
    }
}