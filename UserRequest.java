import java.util.Date;

public class UserRequest {
   Long requestTime; // in milli sec
   SelectionStrategyEnum type;
   String name;
   Long processingTime = 0L;

   public UserRequest(Long req, SelectionStrategyEnum type, String name, Long processingTime) {
        this.requestTime = req;
        this.type = type;
        this.name = name;
        this.processingTime = processingTime;
   }

    public SelectionStrategyEnum getType() {
        return type;
    }

    public void setType(SelectionStrategyEnum type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(Long requestTime) {
        this.requestTime = requestTime;
    }
    public Long getProcessingTime() {
        return processingTime;
    }


    @Override
    public String toString() {
        return "UserRequest [requestTime=" + requestTime + ", type=" + type + ", name=" + name + "]";
    }

    
}
