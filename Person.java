abstract class Person 
{
    protected String name;
    protected String phoneNum;
    protected String CNIC;

    public Person(String name, String phoneNum, String CNIC) {
        this.name = name;
        this.phoneNum = phoneNum;
        this.CNIC = CNIC;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getCNIC() {
        return this.CNIC;
    }

    public void setCNIC(String CNIC) {
        this.CNIC = CNIC;
    }

}
