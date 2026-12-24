import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

class FinancialTracker{

	class Transaksi{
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
			this.tanggal = tanggal;
		}
	}

	class SavingGoals{
		String nama;
		double target;
		double terkumpul;

		SavingGoals(String nama, double target, double terkumpul){
			this.nama = nama;
			this.target = target;
			this.terkumpul = terkumpul;
		}

		double persentase(){
			return terkumpul/target * 100;
		}
	}

	static final String USERNAME = "powerpuff";
	static final String PASSWORD = "3girls";

	static final String[] KATEGORI_PEMASUKAN = {"Uang saku", "Gaji", "Tabungan", "Penjualan", "Freelance", "Beasiswa", "Bonus"};
	static final String[] KATEGORI_PENGELUARAN = {"Makanan", "Transportasi", "Kebutuhan kuliah", "Hiburan"};
	static final String[] PRIODE = {"Harian", "Mingguan", "Bulanan"};

	static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
	static String rupiah(double nominal){
		DecimalFormat format = new DecimalFormat("#,###");
	}

	public static void login(Scanner input) {
		boolean berhasil = false;

		while (berhasil) {
			System.out.println("Username : ");
			String user = input.nextLine();
			System.out.println("Password : ");
			String pass = input.nextLine();

			if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
				berhasil  = true;
				System.out.println("Login Berhasil!");
			} else {
				System.out.println("Login Gagal! Username atau Password Salah.\n");
			}

		}
	}

	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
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
				System.out.println("Menu Savig Goals");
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

	public static void tambahTransaksi(Scanner input, String jenis){
		if (jumlahTransaksi >= daftarTransaksi.length){
			System.out.println("Penyimpanan Transaksi Sudah Penuh");
			return;
		}

		System.out.println("\n===== TAMBAH " + jenis.toUpperCase() + "====="); //toUpperCase hanya agar hurufnya menjadi huruf kapital.

		System.out.println("Masukkan Keterangan : ");
		String keterangan = input.nextLine();
	}
}
