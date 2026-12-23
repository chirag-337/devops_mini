class Seats implements Action {
    public String run(Desk d, String train, String input) {
        return "Available seats on " + train + " = " + d.remaining(train);
    }
}
