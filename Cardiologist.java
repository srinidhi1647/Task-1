class Doctor {

    String name = "Dr. Ravi";

    void checkBP() {
        System.out.println("Doctor checks blood pressure");
    }

    void checkPulse() {
        System.out.println("Doctor checks pulse");
    }
}

class Cardiologist extends Doctor {

    void treatHeart() {
        System.out.println("Cardiologist treats heart problems");
    }

    public static void main(String[] args) {

        Cardiologist c = new Cardiologist();

        System.out.println(c.name);

        c.checkBP();
        c.checkPulse();
        c.treatHeart();
    }
}
