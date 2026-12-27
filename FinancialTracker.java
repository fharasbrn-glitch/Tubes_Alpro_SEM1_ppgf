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
			if(target <= 0){
				return 0;
			}
			return (terkumpul/target) * 100;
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

		login(input);

		int fitur = 0;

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

			String rawPilihan = input.nextLine().trim();
			try{
				fitur = Integer.parseInt(rawPilihan);
			} catch (NumberFormatException ext) {
				System.out.println("Input Angka : ");
				continue;
			}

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
	// Fitur 1&2 : Pemasukan / Pengeluaran
	public static void tambahTransaksi(String jenis){
		String[] daftarKategori;
		if (jenis.equals("Pemasukan")){
			daftarKategori = KATEGORI_PEMASUKAN;
		} else {
			daftarKategori = KATEGORI_PENGELUARAN;
		}

		System.out.println("\n===== TAMBAH " + jenis.toUpperCase() + "====="); //toUpperCase hanya agar hurufnya menjadi huruf kapital.
		String keterangan = bacaTeks("MAsukkan Keterangan : ");
		String kategori = pilihOpsi("Pilih Kategori : ", daftarKategori);

		double nominal = 0;
		while (nominal <= 0) {
			nominal = bacaDesimal("Masukkan Nominal (> 0): ");
			if (nominal <= 0) {
				System.out.println("Nominal harus lebih dari 0!");
			}
		}

		String tanggal = bacaTeks("Masukkan Tanggal (misal 09/11/2026) : ");

		daftarTransaksi.add(new Transaksi(jenis, keteranagan, kategori, nominal, tanggal));
		System.out.println("Data " + jenis + " berhasil disimpan.");
	}
}

















