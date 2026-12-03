public class Main {    
    public static void main(String[] args) {
        Date date = new Date(2026, 02, 22);
        Date date2 = new Date(2024, 10, 3);

        System.out.println(date.getDay());
        System.out.println(date.getMonth());
        System.out.println(date.isLeeap());
        System.out.println(date2.isLeeap());

        if (date.equal(date2)) {
            System.out.println("Date is equal.");
        } else {
            System.out.println("Date not equal.");
        }

        Date date3 = date.clone();

        System.out.println(date3.getDay());
    }
}
