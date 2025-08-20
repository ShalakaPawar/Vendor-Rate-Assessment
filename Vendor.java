
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.*;



public class Vendor {
    String id;
    String name;
    AtomicInteger rate = new AtomicInteger();
    Long timestamp;
    VendorRateConfig vendorRateConfig;
    VendorRateTracker vendorRateTracker;
    AtomicLong busyTill = new AtomicLong();

    public Vendor(String name, Integer rate, Long timespan, Long threshold,  Integer negDeltaRate, Integer posDeltaRate){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.rate.set(rate);
        this.timestamp = System.currentTimeMillis();
        this.vendorRateConfig = new  VendorRateConfig(timespan, threshold, posDeltaRate, negDeltaRate);
        this.vendorRateTracker = new VendorRateTracker(vendorRateConfig);
    }

    public VendorRateConfig getVendorRateConfig() {
        return vendorRateConfig;
    }

    public void setVendorRateConfig(VendorRateConfig vendorRateConfig) {
        this.vendorRateConfig = vendorRateConfig;
    }

    public AtomicInteger getRate() {
        return rate;
    }

    public void setRate(Integer rate) {
        this.rate = new AtomicInteger(rate);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public VendorRateTracker getVendorRateTracker() {
        return vendorRateTracker;
    }

    public void setVendorRateTracker(VendorRateTracker vendorRateTracker) {
        this.vendorRateTracker = vendorRateTracker;
    }

    @Override
    public String toString() {
        return "Vendor [ id=" + id + ", name=" + name + ", rate=" + rate + ", timestamp=" + timestamp
                + ",\n vendorRateConfig=" + vendorRateConfig.toString() + ",\n vendorRateTracker=" + vendorRateTracker.toString() + "\n]";
    }

    public AtomicLong getBusyTill() {
        return busyTill;
    }

    public void setBusyTill(Long busyTill) {
        this.busyTill.set(busyTill);
    }

    public boolean isAvailable(long currentTime) {
        return currentTime >= busyTill.get();
    }
    
}
