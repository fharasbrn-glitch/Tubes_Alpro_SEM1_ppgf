import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

class FinancialTracker{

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
			this.tanggal = tanggal;
		}
	}

	static class SavingGoals{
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

	static class Budget {
		String kategori;
		String priode;
		double batasAnggaran;

		Budget(String kategori, String priode, double batasAnggaran){
			this.kategori = kategori;
			this.priode = priode;
			this.batasAnggaran = batasAnggaran;
		}
	}

	static final String USERNAME = "powerpuff";
	static final String PASSWORD = "3girls";

	static final String[] KATEGORI_PEMASUKAN = {"Uang saku", "Gaji", "Tabungan", "Penjualan", "Freelance", "Beasiswa", "Bonus", "Hadiah", "Lainnya"};
	static final String[] KATEGORI_PENGELUARAN = {"Makanan", "Transportasi", "Kebutuhan kuliah", "Hiburan", "Lainnya"};
	static final String[] PRIODE = {"Harian", "Mingguan", "Bulanan"};
	static final String[] KATEGORI_BUDGET = {"Semua Kategori", "Makanan", "Transportasi", "Kebutuhan kuliah", "Hiburan","Lainnya"};

	static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
	static String rupiah(double nominal){
		DecimalFormat format = new DecimalFormat("#,###");
		return "Rp" + format.format(nominal).replace(',', '.');
	}

	public static void login(Scanner input) {
		boolean berhasil = false;

		while (!berhasil) {
			System.out.print("Username : ");
			String user = input.nextLine();
			System.out.print("Password : ");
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
			for (int i = 0; i < pilihan.length; i++){
				System.out.println((i + 1) + " . " + pilihan[i]);
			}
			System.out.print("Pilih : ");

			try {
				int nomor = Integer.parseInt(input.nextLine().trim());
				if (nomor >= 1 && nomor <= pilihan.length){
					return pilihan[nomor - 1];
				}
			} catch (NumberFormatException e){

			} 
			System.out.println("Pilihan Tidak Valid!");
		}
	}

	static double inputNominal(Scanner input) {
		while (true) {
			System.out.print("Masukkan Nominal : Rp ");
			String teks = input.nextLine().trim().replace(".", "").replace(",", ".");

			try {
				double nominal = Double.parseDouble(teks);
				if (nominal > 0 && !Double.isInfinite(nominal)) {
					return nominal;
				}
			} catch (NumberFormatException e) {
				// bukan angka, lanjut ke pesan di bawah
			}
			System.out.println("Nominal harus berupa angka lebih dari 0!");
		}
	}

	static double inputTabunganAwal(Scanner input){
		while  (true){
			System.out.println("Masukkan Tabungan Awal : Rp ");
			String teks = input.nextLine().trim().replace(".","").replace(",",".");

			try{
				double nominal = Double.parseDouble(teks);
				if (nominal >= 0 && !Double.isInfinite(nominal)) {
					return nominal;
				}
			}

			catch (NumberFormatException e){

			}

			System.out.println("Nominal Harus Berupa Angka dan Tidak Boleh Negatif!");
		}
	}

	static int inputHariTersisa(Scanner input){
		while (true){
			System.out.println("Masukkan jumlah hari tersisa dalam periode : ");
			try{
				int hari = Integer.parseInt(input.nextLine().trim());
				if (hari > 0){
					return hari;
				}
			}

			catch (NumberFormatException e){

			}

			System.out.println("Jumlah Hari Tersisa Harus Lebih dari Nol!");
		}
	}

	public static void tambahTransaksi(Scanner input, String jenis){
		System.out.println("\n===== TAMBAH" + jenis.toUpperCase() + "======");

		String kategori;
		

		if (jenis.equals("Pemasukan")){
			kategori = pilihMenu(input, "jenis pemasukan", KATEGORI_PEMASUKAN);
		} else {
			kategori = pilihMenu(input, "kategori pengeluaran", KATEGORI_PENGELUARAN);
		}

		System.out.print("Masukkan Keterangan : ");
		String keterangan = input.nextLine();
		double nominal = inputNominal(input);

		System.out.print("Masukkan Tanggal (dd, mm, yyyy) : ");
		String tanggal = input.nextLine();

		daftarTransaksi.add(new Transaksi(jenis, keterangan, kategori, nominal, tanggal));

		System.out.println(jenis + " " + rupiah(nominal) + " berhasil disimpan!");

		if (jenis.equals("Pengeluaran")){
			cekPeringatanBudgetOtomatis(kategori);
		}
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

		String baris = "%-12s %-12s %-17s %16s  %s%n";
		System.out.printf(baris, "Tanggal", "Jenis", "Kategori", "Nominal", "Keterangan");
		for (Transaksi t : daftarTransaksi){
			System.out.printf(baris, t.tanggal, t.jenis, t.kategori, rupiah(t.nominal), t.keterangan);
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

	static ArrayList<SavingGoals> daftarGoals = new ArrayList<>();
	static ArrayList<Budget> daftarBudget = new ArrayList<>();

	static void menuSavingGoals(Scanner input){
		String pilih = pilihMenu(input, "Saving Goals", new String[]{"Tambah Target", "Isi Tabungan", "Lihat Target" });

		if (pilih.equals("Tambah Target")){
            System.out.print("Nama target : ");
            String nama = input.nextLine();

            System.out.println("Jumlah target");
            double target = inputNominal(input);
            double terkumpul = inputTabunganAwal(input);

            if(terkumpul > target){
            	System.out.println("tabungan Awal Melebihi Target! Naikkan Target Mnejadi " + rupiah(terkumpul) + "? (y/n) : ");
            	String konfrimasi = input.nextLine().trim();
            	if (konfrimasi.equalsIgnoreCase("y")){
            		target = terkumpul;
            	} else {
            		System.out.println("Target dibatalkan karena tabungan melebihi target.");
            		return;
            	}
            }

            daftarGoals.add(new SavingGoals(nama, target, terkumpul));
            System.out.println("Target berhasil disimpan!");
            return;
        }	
        if (daftarGoals.isEmpty()){
        	System.out.println("Belum ada target");
        	return;
        }	
        for (int i = 0; i < daftarGoals.size(); i++){
            SavingGoals g = daftarGoals.get(i);
            System.out.printf("%d. %s : %s dari %s (%.1f%%)%n", i + 1, g.nama, rupiah(g.terkumpul), rupiah(g.target), g.persentase());
        }
        if (pilih.equals("Isi Tabungan")){
            System.out.print("Pilih nomor target : ");
            try {
                int nomor = Integer.parseInt(input.nextLine().trim());
                if (nomor < 1 || nomor > daftarGoals.size()){
                    System.out.println("Nomor tidak valid!");
                    return;
                }
                SavingGoals g = daftarGoals.get(nomor - 1);
                double tambah = inputNominal(input);
                double totalBaru = g.terkumpul + tambah;

                if (totalBaru > g.target){
                	System.out.println("Total tabungan (" + rupiah(totalBaru) + "melebihi target (" + rupiah(g.target) + "). Ubah target menjadi " + rupiah(totalBaru) + "? (y/n) : ");
                	String konfrimasi = input.nextLine().trim();
                	if (konfrimasi.equalsIgnoreCase("y")){
                		g.target = totalBaru;
                	} else {
                		System.out.println("Penambahan tabungan dibatalkan.");
                		return;
                	}
                }

                g.terkumpul = totalBaru;
                System.out.printf("Tabungan masuk! Sekarang %.1f%%%n", g.persentase());
            } catch (NumberFormatException e){
                System.out.println("Nomor tidak valid!");
            }
        }
    }

    static double hitungPengeluaranBudget(Budget b){
    	double totalKeluar = 0;
    	for (Transaksi t : daftarTransaksi){
    		if (t.jenis.equals("Pengeluaran")){
    			if (b.kategori.equals("Semua Kategori") || t.kategori.equals(b.kategori)){
    				totalKeluar += t.nominal;
    			}
    		}
    	}
    	return totalKeluar;
    }

    static void cekPeringatanBudgetOtomatis(String kategori){
    	for (Budget b : daftarBudget){
    		if (b.kategori.equals("Semua Kategori") || b.kategori.equals(kategori)){
    			double terpakai = hitungPengeluaranBudget(b);
    			double persen = (terpakai / b.batasAnggaran) * 100;
    			if (persen >= 100){
    				System.out.printf("[PERINGATAN] Penggunan Anggran %s (%s) mencapai %.1f%% (>= 80%%) !%n", b.kategori, b.priode, persen);
    			} else if (persen >= 80) {
    				System.out.printf("[PERINGATAN] Pengunaan anggran %s (%s) mencapai %.1f%% (>= 80%%)!%n", b.kategori, b.priode, persen);
    			}
    		}
    	}
    }

    static void menuBudget(Scanner input) {
		String pilih = pilihMenu(input, "Budget & Pengeluaran Harian",
				new String[]{"Atur Anggaran", "Cek Anggaran & Batas Harian"});

		if (pilih.equals("Atur Anggaran")) {
			String kategori = pilihMenu(input, "Kategori / Jenis Anggaran", KATEGORI_BUDGET);
			String priode = pilihMenu(input, "Periode Anggaran", PRIODE);
			double batas = inputNominal(input);

			for (Budget b : daftarBudget) {
				if (b.kategori.equals(kategori) && b.priode.equals(priode)) {
					b.batasAnggaran = batas;
					System.out.println("Anggaran diperbarui : " + kategori + " (" + priode + ") = " + rupiah(batas));
					return;
				}
			}

			daftarBudget.add(new Budget(kategori, priode, batas));
			System.out.println("Anggaran disimpan : " + kategori + " (" + priode + ") = " + rupiah(batas));
			return;
		}

		if (daftarBudget.isEmpty()) {
			System.out.println("Belum ada anggaran, atur anggaran terlebih dahulu.");
			return;
		}

		System.out.println("\nDaftar Anggaran :");
		for (int i = 0; i < daftarBudget.size(); i++) {
			Budget b = daftarBudget.get(i);
			System.out.println((i + 1) + ". " + b.kategori + " (" + b.priode + ") - " + rupiah(b.batasAnggaran));
		}

		System.out.print("Pilih nomor anggaran : ");
		try {
			int nomor = Integer.parseInt(input.nextLine().trim());
			if (nomor < 1 || nomor > daftarBudget.size()) {
				System.out.println("Nomor tidak valid!");
				return;
			}

			Budget b = daftarBudget.get(nomor - 1);
			double terpakai = hitungPengeluaranBudget(b);
			double sisa = b.batasAnggaran - terpakai;
			double persen = (terpakai / b.batasAnggaran) * 100;

			System.out.println("\n===== STATUS ANGGARAN =====");
			System.out.println("Kategori/Jenis : " + b.kategori + " (" + b.priode + ")");
			System.out.println("Batas Anggaran : " + rupiah(b.batasAnggaran));
			System.out.println("Terpakai       : " + rupiah(terpakai) + String.format(" (%.1f%%)", persen));
			System.out.println("Sisa Anggaran  : " + rupiah(sisa));

			if (persen >= 100) {
				System.out.println("Peringatan     : Anggaran sudah terlampaui!");
			} else if (persen >= 80) {
				System.out.println("Peringatan     : Penggunaan anggaran mencapai >= 80%!");
			} else {
				System.out.println("Status         : Aman");
			}

			int hariTersisa = inputHariTersisa(input);
			if (sisa > 0) {
				double batasHarian = sisa / hariTersisa;
				System.out.println("Batas pengeluaran harian (" + hariTersisa + " hari tersisa) : " + rupiah(batasHarian));
			} else {
				System.out.println("Batas pengeluaran harian : Rp0 (sisa anggaran habis/minus).");
			}
		} catch (NumberFormatException e) {
			System.out.println("Nomor tidak valid!");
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

			System.out.print("Pilih Menu : ");

			try {
				fitur = Integer.parseInt(input.nextLine().trim());
			} catch (NumberFormatException e){
				fitur = 0;
			}

			switch (fitur){
			case 1:
				tambahTransaksi(input, "Pemasukan");
				break;
			case 2:
				tambahTransaksi(input, "Pengeluaran");
				break;
			case 3:
				tampilkanRiwayat();
				break;
			case 4:
				tampilkanSaldo();
				break;
			case 5:
				tampilkanPresentase();
				break;
			case 6:
				menuSavingGoals(input);
				break;
			case 7:
				menuBudget(input);
				break;
			case 8:
				System.out.println("Terima Kasih");
				break;
			default:
				System.out.println("Pilihan Tidak Valid!");
			}

		} while (fitur != 8);
	}
}	