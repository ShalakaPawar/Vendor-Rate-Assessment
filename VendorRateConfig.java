import java.util.*;

public class VendorRateConfig {
    Integer posDeltaRate;
    Integer negDeltaRate;

    Long timespan; // for now milliseconds 
    Long thresholdPoint; // stored in millisec

    public VendorRateConfig(Long timespan, Long threshold, Integer posDeltaRate,  Integer negDeltaRate){
        this.timespan = timespan;
        this.thresholdPoint = threshold;
        this.posDeltaRate = posDeltaRate;
        this.negDeltaRate = negDeltaRate;
    }


    public Integer getNegDeltaRate() {
        return negDeltaRate;
    }

    public void setNegDeltaRate(Integer negDeltaRate) {
        this.negDeltaRate = negDeltaRate;
    }

    public Integer getPosDeltaRate() {
        return posDeltaRate;
    }

    public void setPosDeltaRate(Integer posDeltaRate) {
        this.posDeltaRate = posDeltaRate;
    }

    public boolean hasCrossedThreshold(Long startTime) {
        Long currentTime = System.currentTimeMillis();

        if(startTime + thresholdPoint >= currentTime){
            return true;
        }
        return false;
    }

    public Long getTimespan() {
        return timespan;
    }

    public void setTimespan(Long timespan) {
        this.timespan = timespan;
    }

    public Long getThresholdPoint() {
        return thresholdPoint;
    }

    public void setThresholdPoint(Long thresholdPoint) {
        this.thresholdPoint = thresholdPoint;
    }


    @Override
    public String toString() {
        return "VendorRateConfig [posDeltaRate=" + posDeltaRate + ", negDeltaRate=" + negDeltaRate + ", timespan="
                + timespan + ", thresholdPoint=" + thresholdPoint + "]";
    }
    
}
