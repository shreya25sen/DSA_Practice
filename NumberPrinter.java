class NumberPrinter extends Thread {
    private final int start;
    private final int end;

    public NumberPrinter(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        if (Thread.currentThread().getName().equals("OddThread")) {
            printOddNumbers();
        } else {
            printEvenNumbers();
        }
    }

    private void printOddNumbers() {
        for (int i = start; i <= end; i += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }

    private void printEvenNumbers() {
        for (int i = start + 1; i <= end; i += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }


// class main {
    public static void main(String[] args) {
        NumberPrinter oddThread = new NumberPrinter(1, 20);
        NumberPrinter evenThread = new NumberPrinter(1, 20);

        oddThread.setName("OddThread");
        evenThread.setName("EvenThread");

        oddThread.setPriority(Thread.MAX_PRIORITY);
        evenThread.setPriority(Thread.MIN_PRIORITY);

        oddThread.start();
        evenThread.start();
    }
}
