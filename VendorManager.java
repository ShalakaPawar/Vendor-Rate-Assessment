import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class VendorManager {

    private List<Vendor> vendorList;
    private ScheduledExecutorService scheduler;

    public void shutDownScheduler() {
        scheduler.shutdown();
    }

    public VendorManager( List<Vendor> vendorList){
        this.vendorList = vendorList;
        startBackgroundRateUpdater();
    }

    public List<Vendor> getVendorList() {
        return vendorList;
    }


    public void addVendor(Vendor vendor){
        this.vendorList.add(vendor);
    }

    public void removeVendor(Vendor vendor){
        this.vendorList.remove(vendor);
    }

    public Vendor getBestTypeVendor(UserRequest userRequest){
        SelectionStrategyEnum strategyEnum = userRequest.getType();
        int min = Integer.MAX_VALUE;
        long curr = System.currentTimeMillis();
        List<Vendor> possVendor = new ArrayList<>();

        System.out.println("[getBestTypeVendor] All vendors: " + vendorList);

        for(Vendor v : vendorList){
            int currentRate = v.getRate().get();
        
            if(v.getRate().get() == min){
                possVendor.add(v);
            } else if(currentRate < min){
                possVendor.clear();
                possVendor.add(v);
                min = currentRate;
            }
        }

        System.out.println("[getBestTypeVendor] minRate=" + min);

        Vendor bestVendor = null;
        for (Vendor v : possVendor) {
            if (v.getBusyTill().get() <= curr) {
                return v;
            }
            if (bestVendor == null || v.getBusyTill().get() < bestVendor.getBusyTill().get()) {
                bestVendor = v;
            }
        }

        return bestVendor;
    }

    public synchronized void purchase(UserRequest userRequest){
        
        Vendor v = getBestTypeVendor(userRequest);
        v.setBusyTill(System.currentTimeMillis() + userRequest.getProcessingTime());

        System.out.println("The best found vendor - " + v.toString());

        modifyVendorConfig(v);

        Transaction tnx = new Transaction(userRequest, v.getName(), v.getRate().get());
        System.out.println(tnx.toString());
    }

    private void startBackgroundRateUpdater() {
        scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(() -> {
            try {
                for (Vendor v : vendorList) {
                    modifyVendorConfig(v);
                }
            } catch (Exception e) {
                System.out.println("Error in backgoround updator " + e.getMessage());
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    private void modifyVendorConfig(Vendor v) {
        VendorRateTracker tracker = v.getVendorRateTracker();
        VendorRateConfig config = v.getVendorRateConfig();

        Integer deltaRate = tracker.process(v.getName(), config);

        if (deltaRate != null) {
            int oldRate = v.getRate().get();
            v.getRate().addAndGet(deltaRate);

            System.out.println("Updating vendor ts=" + System.currentTimeMillis() + 
            ", vendor=" + v.getName() + ", oldRate=" + oldRate + ", delta=" + (deltaRate >= 0 ? "+" : "") + deltaRate + ", newRate=" + v.getRate().get() + ", elapsed=" + (System.currentTimeMillis() - tracker.getStartTime()) + "ms");
            
            v.setVendorRateTracker(new VendorRateTracker(config));
        }
    }
}
