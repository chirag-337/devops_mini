class CheckValidation {
    public static void main(String[] args) {
        Desk d = new Desk();
        Action a = new Validation();

        assert a.run(d, "101", "123").equals("Invalid name");
        assert a.run(d, "101", "Asha").equals("Name accepted");
        assert a.run(d, "101", "Asha Kumar").equals("Name accepted");

        System.out.println("PASS");
    }
}