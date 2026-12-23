class Trains implements Action {
    public String run(Desk d, String train, String input) {
        StringBuilder list = new StringBuilder();
        for (String id : new java.util.TreeSet<>(d.routes.keySet()))
            list.append(id).append("  ").append(d.routes.get(id)).append("\n");
        return list.toString();
    }
}
