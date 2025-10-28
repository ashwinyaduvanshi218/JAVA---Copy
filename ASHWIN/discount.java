package ASHWIN;
class discount {

    
    double getDiscountedPrice(double price) {
        double discount = price * 0.10; 
        return price - discount;
    }

   
    double getDiscountedPrice(double price, double percentage, double festivalBonus) {
        double totalDiscount = price * (percentage / 100) + festivalBonus;
        return price - totalDiscount;
    }

    public static void main(String[] args) {
        discount dc = new discount();

        
        double finalPrice1 = dc.getDiscountedPrice(1000);
        System.out.println("Final Price with 10% discount: ₹" + finalPrice1);

        
        double finalPrice2 = dc.getDiscountedPrice(1000, 15, 100);
        System.out.println("Final Price with 15% + ₹100 festival bonus discount: ₹" + finalPrice2);
    }
}


