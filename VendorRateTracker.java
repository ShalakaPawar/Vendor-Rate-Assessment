import java.util.concurrent.atomic.AtomicInteger;

public class VendorRateTracker {

    AtomicInteger countBeforeThreshold = new AtomicInteger();
    AtomicInteger countAfterThreshold = new AtomicInteger();
    Long startTime;
    Long endTime;

    public VendorRateTracker(VendorRateConfig config) {
        countBeforeThreshold.set(0);
        countAfterThreshold.set(0);
        startTime = System.currentTimeMillis();
        endTime = System.currentTimeMillis() + config.getTimespan();
    }

    public Integer getDelta(){
        return countAfterThreshold.get() - countBeforeThreshold.get();
    }

    public Integer process(String vendor, VendorRateConfig config){

        Long currTime = System.currentTimeMillis();
        System.out.println();

        if(this.endTime < currTime){
            Integer delta = getDelta();
            System.out.println(vendor + " Tracker window completed (elapsed=" + (currTime - startTime) + "ms), delta=" + delta);

            if(delta > 0) return config.getPosDeltaRate();
            else if(delta < 0) return (-1)*config.getNegDeltaRate();
            
        } else {
            if(config.hasCrossedThreshold(startTime)){
                countAfterThreshold.incrementAndGet();
            } else {
                countBeforeThreshold.incrementAndGet();
            }
            System.out.println(vendor + " Tracker active (elapsed=" + (currTime - startTime) + "ms), counts=" +
                "before=" + countBeforeThreshold.get() + ", after=" + countAfterThreshold.get());

        }
        return null;
    }

    @Override
    public String toString() {
        return "VendorRateTracker [countBeforeThreshold=" + countBeforeThreshold + ", countAfterThreshold="
                + countAfterThreshold + ", startTime=" + startTime + ", endTime=" + endTime + "]";
    }

    public Long getStartTime() {
        return startTime;
    }
    
    
}
