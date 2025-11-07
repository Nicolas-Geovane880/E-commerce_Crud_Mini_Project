package E_Commerce.EcommerceTest.entity;

public enum Category {
    ELECTRONIC ("Electronics"),
    FURNITURE ("Furniture"),
    DECORATION ("Decorations"),
    TO_HOME ("To home"),
    TOY ("Toys"),
    ACCESSORY ("Accessories"),
    CLOTHES ("Clothes");

    private final String category;

    Category(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }
}

