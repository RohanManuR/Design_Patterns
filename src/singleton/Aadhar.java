package singleton;

public class Aadhar {

    private long aadharNo;
    private static Aadhar aadhar;
    private Aadhar(long aadharNo) {
        this.aadharNo = aadharNo;
    }

    public static Aadhar getInstance(long aadharNo) {
        if(Aadhar.aadhar == null){
            System.out.println("your aadhar created successfully,...");
            Aadhar.aadhar = new Aadhar(aadharNo);
        }
        else {
            System.out.println("your aadhar is already exist,....");
        }
        return aadhar;
    }

    public long getAadharNumber() {
        return aadharNo;
    }
}
