class Customer
{
    int customerId;
    String customerName;
    String city;

    Customer(int customerId, String customerName, String city)
    {
        this.customerId = customerId;
        this.customerName = customerName;
        this.city = city;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;

        if(!(obj instanceof Customer))
            return false;

        Customer c = (Customer) obj;

        return this.customerId == c.customerId &&
               this.customerName.equals(c.customerName) &&
               this.city.equals(c.city);
    }

    @Override
    public int hashCode()
    {
        return java.util.Objects.hash(customerId, customerName, city);
    }
}