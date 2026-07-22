class Game {
    private long a;
    private long b;
    private long k;

    Game(long a, long b, long k) {
        this.a = a;
        this.b = b;
        this.k = k;
    }

    public void gameWinner() {
        if (this.a % this.k == 0 && this.b % this.k == 0) {
            System.out.println("Both");
        } else if (this.a % this.k == 0) {
            System.out.println("Memo");
        } else if (this.b % this.k == 0) {
            System.out.println("Momo");
        } else {
            System.out.println("No One"); // Note the capital 'O'
        }
    }
}