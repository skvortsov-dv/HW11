public class C {
    public static int findDeliveryTime (int deliveryDistance) {
        int deliveryTime;

        if (deliveryDistance <= 20) {
            deliveryTime = 1;
        } else if (deliveryDistance <= 60) {
            deliveryTime = 2;
        } else if (deliveryDistance <= 100) {
            deliveryTime = 3;
        } else {
            System.out.println("Доставка невозможна");
            return -1;
        }

        return deliveryTime;
    }

    public static void main(String[] args) {
        System.out.println(findDeliveryTime(65));
    }

}
