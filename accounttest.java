package Bupasha;

public class accounttest {
    public static void main(String[] args) {
        savingacount account1 = new savingacount();
        account1.nama = "John Doe";
        account1.saldo = 1000.0;
        account1.bunga = 0.02;
        account1.cetak();

        savingacount account2 = new savingacount();
        account2.nama = "Jane Smith";
        account2.saldo = 2000.0;
        account2.cetak();

    
    }
    
}
