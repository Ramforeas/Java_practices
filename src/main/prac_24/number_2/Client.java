package main.prac_24.number_2;

class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    public Chair getChair() {
        return this.chair;
    }

    public void sit() {
        System.out.println("Siting...");
    }
}


