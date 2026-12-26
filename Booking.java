class Booking implements Action {
    public String run(Desk d, String train, String input) {
        if (!d.valid(input)) return "Invalid passenger name";
        if (d.remaining(train) <= 0) return "Sold out";
        int id = d.next++;
        d.tickets.put(id, new Desk.Ticket(train, input));
        return "Booked ticket " + id + " on " + train;
    }
}
