class Validation implements Action {
    public String run(Desk d, String train, String input) {
        return d.valid(input) ? "Name accepted" : "Invalid name";
    }
}
