class P7{
    void transfer(long acno,double amount){
        System.out.println("NEFT fund");
        System.out.println("account number"+acno);
        System.out.println("amount"+amount);
        System.out.println("zero transaction fee");

    }
    void transfer(String upiid,double amount){
        if(amount>10000){
            System.out.println("transaction failed");
        }
        else
        System.out.println("UPI fund");
        System.out.println("UPI ID"+upiid);
        System.out.println("amount"+amount);
    }
    void transfer(long acno,double amount,boolean isimmediate){
        if(isimmediate=true){
            double fee=5+(5*18/100.00);
            System.out.println("IMPS fund");
            System.out.println("account number"+acno);
            System.out.println("amount"+amount);
            System.out.println("transaction fee"+fee);
        }
        else{
            transfer(acno,amount);
        }
    }
    void transfer(String mobno,int amount){
        System.out.println("Mobile fund");
        System.out.println("mobile number"+mobno);
        System.out.println("amount"+amount);
    }
    public static void main(String[] args) {
        P7 obj=new P7();
        obj.transfer(1234567890,10000);
        obj.transfer("abc@upi",5000);
        obj.transfer(1234567890,10000,true);
        obj.transfer("9876543210",5000);
    }
}
    