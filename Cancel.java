class Cancel implements Action {
    public String run(Desk d, String train, String input) {
        try {
            int id = Integer.parseInt(input);
            Desk.Ticket old = d.tickets.remove(id);

            return old == null
                    ? "Cancellation failed: Ticket not found"
                    : "Cancelled " + id + " on " + old.train();

        } catch (NumberFormatException e) {
            return "Enter a numeric ticket number";
        }
    }
}