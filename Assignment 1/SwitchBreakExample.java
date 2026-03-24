class SwitchBreakExample {
    public static void main(String[] args) {
        int dayNumber = 2;
        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            default:
                System.out.println("Invalid Day");
        }
    }
}