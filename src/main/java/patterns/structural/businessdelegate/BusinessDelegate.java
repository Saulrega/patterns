package patterns.structural.businessdelegate;

public class BusinessDelegate {
    private BusinessLookup lookup = new BusinessLookup();
    private BusinessService businessService;
    private String serviceType;

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void doTask() {
        businessService = lookup.getBusinessService(serviceType);
        businessService.doProcessing();
    }
}
