public record Computer(String computerName, int computerRam) {
    @Override
    public String toString() {
        return "Computer name: '" + computerName + "', ram: " + computerRam + " GB";
    }
}