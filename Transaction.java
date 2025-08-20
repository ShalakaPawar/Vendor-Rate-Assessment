public class Transaction {

    UserRequest userRequest;
    String vendorName;
    Integer vendorRate;


    public Transaction(UserRequest ur, String vName, Integer vRate){
        this.userRequest = ur;
        this.vendorName = vName;
        this.vendorRate = vRate;
    }


    @Override
    public String toString() {
        return "Transaction [userRequest=" + userRequest + ", vendorName=" + vendorName + ", vendorRate=" + vendorRate
                + "]";
    }
    
}
