abstract class UEntityCore {
    protected String coreId;
    public abstract String fetchId();
}

class UUserBase extends UEntityCore {
    protected String uFullName;
    protected String uMail;
    protected String uLivingAddress;
    protected String uPhone;
    protected String uRole;

    public void actSignup() {}
    public void actLogin() {}
    public void actModifyProfile() {}
    public String fetchId() { return coreId; }
}

class UClientUser extends UUserBase {
    private int loyaltyScore;
    public void addLoyaltyPoints(int pts) { this.loyaltyScore += pts; }
}

class UAdminUser extends UUserBase {
    public void pushAdminLog(String action) {}
}

class UCategoryUnit extends UEntityCore {
    private String catLabel;
    public String fetchId() { return coreId; }
}

class UProductItem extends UEntityCore {
    private String pName;
    private String pDesc;
    private double pCost;
    private int pStockQty;
    private UCategoryUnit pCategory;

    public void doCreateProduct() {}
    public void doUpdateProduct() {}
    public void doRemoveProduct() {}
    public String fetchId() { return coreId; }
}

class UCartItem {
    private UProductItem cartProd;
    private int cartQty;
}

class UOrderPack extends UEntityCore {
    private String oCreatedDate;
    private String oState;
    private UClientUser oClientBind;
    private java.util.List<UCartItem> oLineItems;
    private double oTotalPrice;
    private UDeliveryFlow delivUnit;
    private UPromoToken appliedPromo;

    public void doPlaceOrder() {}
    public void doCancelOrder() {}
    public void doPayOrder() {}
    public String fetchId() { return coreId; }
}

class UPromoToken extends UEntityCore {
    private String promoCode;
    private double promoPercent;
    public boolean applyToOrder(UOrderPack order) { return true; }
    public String fetchId() { return coreId; }
}

class UFinancePayment extends UEntityCore {
    private String payMethodType;
    private double payAmount;
    private String payStatus;
    private String payDate;

    public void processPayment() {}
    public void doRefund() {}
    public String fetchId() { return coreId; }
}

class UDeliveryFlow extends UEntityCore {
    private String dAddress;
    private String dStatus;
    private UCourierUnit dCourier;

    public void pushShipment() {}
    public void trackFlow() {}
    public void closeDelivery() {}
    public String fetchId() { return coreId; }
}

class UCourierUnit extends UEntityCore {
    private String cName;
    private String cPhone;
    public String fetchId() { return coreId; }
}

class UReviewNote extends UEntityCore {
    private UClientUser rClient;
    private UProductItem rProduct;
    private int rStars;
    private String rMessage;

    public void submitReview() {}
    public String fetchId() { return coreId; }
}
