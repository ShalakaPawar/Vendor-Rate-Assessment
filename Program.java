import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Program {

    public static List<UserRequest> userRequests = new ArrayList<>();
    public static VendorManager vendorManager;

    public static void main( String[] args ) {

        initProgram();
        startProgram();
        
    }

    public static void initProgram(){

        List<Vendor> vendors = new ArrayList<>();
        //String name, Integer rate, Long timespan, Long threshold,  Integer negDeltaRate, Integer posDeltaRate
        vendors.add(new Vendor("SBI", 1, 3000L, 2000L, 1, 1));
        vendors.add(new Vendor("RELI", 1, 5000L, 2500L, 2, 3));
        vendors.add(new Vendor("FGGI", 2, 5000L, 1000L, 2, 3));


        userRequests.add(new UserRequest(2000L, SelectionStrategyEnum.CHEAPEST, "Shalaka", 3000L));

        userRequests.add(new UserRequest(2500L, SelectionStrategyEnum.CHEAPEST, "eweqwe", 1000L));

        userRequests.add(new UserRequest(7000L, SelectionStrategyEnum.CHEAPEST, "asdnvads", 3000L));

        userRequests.add(new UserRequest(10000L, SelectionStrategyEnum.CHEAPEST, "oiuiui", 2000L));

        vendorManager = new VendorManager(vendors);
    }

    public static void startProgram(){
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(userRequests.size());
    
        for(UserRequest ur : userRequests){

            Runnable task = () -> {
                System.out.println("\n Started request - " + ur.toString());
                vendorManager.purchase(ur);

                System.out.println("Completed - " + ur.toString());
                System.out.println();
            };
            scheduler.schedule(task, ur.getRequestTime(), TimeUnit.MILLISECONDS);
        }
        scheduler.shutdown();

        vendorManager.shutDownScheduler();

    }
    
}
