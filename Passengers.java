class Passengers implements Action {
    public String run(Desk d, String train, String input) {
        StringBuilder list = new StringBuilder();
        d.tickets.forEach((id,t) -> list.append(id).append(" | ").append(t.train())
            .append(" | ").append(t.name()).append("\n"));
        return list.isEmpty() ? "No passengers found" : list.toString();
    }
}
