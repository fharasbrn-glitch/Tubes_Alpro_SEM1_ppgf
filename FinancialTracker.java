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

	static String pilihMenu(Scanner input, String judul, String[] pilihan){
		while (true){
			System.out.println("\n" + judul + " : ");
			for (int i = 0; i < pilihan.lenght; i++){
				System.out.println((i + 1) + " . " + pilihan[i]);
			}
			System.out.println("Pilih : ");

			try {
				int nomor = Integer.parseInt(input.nextLine().trim());
				if (nomor >= 0 && !Double.isInfinite(nominal)){
					return nominal;
				}
			} catch (NumberFormatException e){

			} System.out.println("Nominal harus berupa angka lebih dari 0!");
		}
	}

	public static void tambahTransaksi(Scanner input, String jenis){
		System.out.println("\n===== TAMBAH" + jenis.toUpperCase() + "======");

		String kategori;
		String priode = " - ";

		if (jenis.equals("Pemasukan")){
			kategori = pilihMenu(input, "jenis pemasukan", KATEGORI_PEMASUKAN);
		} else {
			priode = pilihMenu(input, "priode", PRIODE);
		}

		System.out.println("Masukkan Keterangan : ");
		String keterangan = input.nextLine();
		double nominal = inputNominal(input);

		System.out.println("Masukkan Tanggal (dd, mm, yyyy) : ");
		String tanggal = input.nextLine();

		daftarTransaksi.add(new Transaksi(jenis, keterangan, kategori, priode, nominal, tanggal));

		System.out.println(jenis + " " + rupiah(nominal) + "berhasil disimpan!");
	}

	static double total(String jenis){
		double hasil = 0;
		for (Transaksi t : daftarTransaksi){
			if (t.jenis.equals(jenis)){
				hasil += t.nominal;
			}
		}
		return hasil;
	}

	static void tampilkanRiwayat(){
		System.out.println("\n===== RIWAYAT TRANSAKSI ======");
		if (daftarTransaksi.isEmpty()){
			System.out.println("Belum ada transaksi");
			return;
		}

		String baris = "%-12s %-12s %-17s %-9s %16s  %s%n";
		System.out.printf(baris, "Tanggal", "Jenis", "Kategori", "Periode", "Nominal", "Keterangan");
		for (Transaksi t : daftarTransaksi){
			System.out.println(baris, t.tanggal, t.kategori, t.priode, rupiah(t.nominal), t.keterangan);
		}
	}

	static void tampilkanSaldo(){
		double masuk = total("Pemasukan");
		double keluar = total("Pengeluaran");

		System.out.println("\n===== SALDO =====");
		System.out.printf("%-18s %16s%n", "Total Pemasukan", rupiah(masuk));
		System.out.printf("%-18s %16s%n", "Total Pengeluaran", rupiah(keluar));
		System.out.printf("%-18s %16s%n", "Saldo", rupiah(masuk - keluar));
	}

	static void tampilkanPresentase(){
		System.out.println("\n===== PENGELUARAN PER KATEGORI =====");
		double semua = total("Pengeluaran");
		if (semua == 0){
			System.out.println("Belum ada pengeluaran");
			return;
		}

		for (String kategori : KATEGORI_PENGELUARAN) {
			double jumlah = total("Pengeluaran");
			if (semua == 0) {
			System.out.println("Belum ada pengeluaran.");
			return;
		}

		for (String kategori : KATEGORI_PENGELUARAN) {
			double jumlah = 0;
			for (Transaksi t : daftarTransaksi) {
				if (t.jenis.equals("Pengeluaran") && t.kategori.equals(kategori)) {
					jumlah += t.nominal;
				}
			}

			double persen = jumlah / semua * 100;

			String batang = "";
			for (int i = 0; i < Math.round(persen / 5); i++) {
				batang += "#";
			}
			System.out.printf("%-17s %-20s %5.1f%%  %s%n", kategori, batang, persen, rupiah(jumlah));

		}
	}

	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int fitur;

		login(input);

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
