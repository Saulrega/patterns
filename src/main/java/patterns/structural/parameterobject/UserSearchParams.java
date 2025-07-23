package patterns.structural.parameterobject;

public class UserSearchParams {
    private final String name;
    private final Integer minAge;
    private final Integer maxAge;
    private final String country;

    public UserSearchParams(String name, Integer minAge, Integer maxAge, String country) {
        this.name = name;
        this.minAge = minAge;
        this.maxAge = maxAge;
        this.country = country;
    }

    public String getName() { return name; }
    public Integer getMinAge() { return minAge; }
    public Integer getMaxAge() { return maxAge; }
    public String getCountry() { return country; }
}
