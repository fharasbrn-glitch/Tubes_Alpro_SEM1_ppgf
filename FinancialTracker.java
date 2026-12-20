import java.util.Arraylist;
import java.util.Scanner;

class FianancialTracker{
	public String = username;


	static class Transaksi{
		String jenis;
		String keterangan;
		String kategori;
		double nominal;
		String tanggal;

<<<<<<< Updated upstream
		Transaksi(String jenis, String keterangan, string kategori, double nominal, string tanggal){
			this.jenis = jenis;
			this.keterangan = keterangan;
			this.kategori = kategori;
			this.nominal = nominal;
			this.tanggal = tanggal
		}
=======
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
>>>>>>> Stashed changes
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
