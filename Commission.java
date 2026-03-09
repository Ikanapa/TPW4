public class Commission extends Hourly
{
    private double totalSales;
    private double commissionRate;

    // Constructor
    public Commission(String name, String address, String phone, String ssn, double rate, double commissionRate)
    {
        super(name, address, phone, ssn, rate); // memanggil constructor Hourly
        this.commissionRate = commissionRate;
        totalSales = 0;
    }

    // Method untuk menambahkan total penjualan
    public void addSales(double totalSales)
    {
        this.totalSales += totalSales;
    }

    // Method untuk menghitung gaji
    public double pay()
    {
        double payment = super.pay(); // gaji dari jam kerja
        payment += totalSales * commissionRate; // tambahan komisi
        totalSales = 0; // reset penjualan setelah dibayar
        return payment;
    }

    // Method untuk menampilkan informasi
    public String toString()
    {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}