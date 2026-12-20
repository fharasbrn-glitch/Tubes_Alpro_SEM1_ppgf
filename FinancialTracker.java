import java.util.Scanner;

public class FinancialTracker {
class FinancialTracker{
	public String = username;


	// DATA LOGIN
	private final String USERNAME = "powerpuff";
	private final String PASSWORD = "3girls";

	private final double BATAS_PERINGATAN = 80.0; //persen

	private final Transaksi[] transaksi = new Transaksi[100];
	private int jumlahTransaksi = 0;

	static class Transaksi{
		String jenis;
		String keterangan;
		String kategori;
		double nominal;
		String tanggal;

		Transaksi(String jenis, String keterangan, String kategori, double nominal, String tanggal){
			this.jenis = jenis;
			this.keterangan = keterangan;
			this.kategori = kategori;
			this.nominal = nominal;
			this.tanggal = tanggal
		}
	}

	public static void main(String[] args){
		FinancialTracker app = new FinancialTracke();
		app.jalankan();
		Scanner input = new Scanner(System.in);

		public void jalankan() {
			login();
		}

		public void login() {
			boolean berhasil = false;
			System.out.println("========== PERSONAL FINANCE TRACKER ==========");
			while (!berhasil)  {
				System.out.println("Username : ");
				String user = input.nextLine();
				System.out.println("Password : ");
				String pass = input.nextLine();

				if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
					berhasil = true;
					System.out.println("Login Berhasil. Selamat Datang!");
				} else {
					System.out.println("Login Gagal! Useraname atau Password Salah.\n");
				}
			}
		}


		int fitur;

		do{
			System.out.println("\n===== PERSONAL FINANCIAL TRACKER =====");
			System.out.println("1. Tambah Pemasukan");
			System.out.println("2. Tambah Pengeluaran");
			System.out.println("3. Riwayat Transaksi");
			System.out.println("4. Tampilkan Saldo");
			System.out.println("5. Peresentase Pengeluaran Per-Kategori");
			System.out.println("6. Saving Goals");
			System.out.println("7. Budget & Batas Harian");
			System.out.println("8. Keluar");

			System.out.println("Pilih Menu : ");
			fitur = input.nextInt();

			switch (fitur){
			case 1:
				System.out.println("Menu Tambah Pemasukan");
				break;
			case 2:
				System.out.println("Menu Tambah Pengeluaran");
				break;
			case 3:
				System.out.println("Menu Riwayat Transaksi");
				break;
			case 4:
				System.out.println("Menu Tampilkan Saldo");
				break;
			case 5:
				System.out.println("Menu Presentase Pengeluaran Per-Kategori");
				break;
			case 6:
				System.out.println("Menu Saving Goals");
				break;
			case 7:
				System.out.println("Menu Budget");
				break;
			case 8:
				System.out.println("Terima Kasih");
				break;
			default:
				System.out.println("System Tidak Valid!");
			}

		} while (fitur != 8);
	}
}
