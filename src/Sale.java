// Task A
public class Sale
{
    private double price;
    private double discount;


    public double getDiscount() {
        return discount;
    }

    public double getPrice() {
        return price;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    Sale(double price, double discount)
    {
        this.price = price;
        this.discount = discount/100;

    }

    public double priceBeforeDiscount()
    {
        return this.price / (1.0-this.discount);
    }



}
