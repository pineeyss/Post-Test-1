# Post-Test-1
Ravina Eka Adiya_2409116078

## Penjelasan Program

### 1. <img width="230" height="42" alt="Tangkapan Layar 2025-09-10 pukul 07 57 24" src="https://github.com/user-attachments/assets/e9256f12-9420-4446-be5c-82d3668a12e5" />
- import java.util.ArrayList;
digunakan untuk menyimpan data destinasi agar mudah ditambah, diubah, atau dihapus.

- import java.util.Scanner;
digunakan untuk membaca input dari pengguna.


### 2. <img width="226" height="29" alt="Tangkapan Layar 2025-09-10 pukul 08 06 41" src="https://github.com/user-attachments/assets/175148ff-1fc0-40f3-9533-05f74829f05f" />
- digunakan untuk mendefinisikan kelas utama tempat program dijalankan.


### 3. <img width="1198" height="398" alt="image" src="https://github.com/user-attachments/assets/0f820f5e-d045-42f9-9593-3587950a34dd" />
- digunakan untuk merepresentasikan data tempat wisata.
- terdapat tiga atribut, yaitu namaDestinasi, tiketDewasa, dan tiketAnak. 
- konstruktor Destinasi(..) digunakan untuk memberi nilai awal pada atribut tersebut saat objek baru dibuat.


### 4. <img width="1058" height="144" alt="image" src="https://github.com/user-attachments/assets/677ab9d0-4a1c-4de0-8e61-a9e28fefca39" />
- method main yang berfungsi untuk menyiapkan komponen utama program. 
- ArrayList<Destinasi> digunakan untuk menyimpan data destinasi wisata, lalu memakai Scanner agar program bisa menerima input dari keyboard.
- variabel pilihanMenu yang dipakai untuk menyimpan pilihan menu yang dimasukkan oleh pengguna.


### 5. <img width="1382" height="372" alt="image" src="https://github.com/user-attachments/assets/bc50cb76-26b6-4a34-928d-7dc31f142544" />
- setiap baris nya digunakan untuk menambahkan objek destinasi baru ke dalam ArrayList.


### 6. <img width="1334" height="374" alt="image" src="https://github.com/user-attachments/assets/c5809643-42e3-4e7e-8010-7fa9236c35de" />
- kode tersebut digunakan untuk menampilkan menu utama program dengan pilihan 1 - 5, yaitu melihat daftar destinasi, menambah destinasi, mengubah data, menghapus data dan juga keluar dari program. 
- scanner.nextInt() digunakan agar pengguna memasukkan pilihan.
- scanner.nextLine() dipakai untuk membersihkan input agar tidak mengganggu proses berikutnya.


### 7. <img width="1732" height="596" alt="image" src="https://github.com/user-attachments/assets/ded176a6-0cfc-440a-81d8-fe40492bf6b2" />
- di case 1 ini, menampilkan semua destinasi yang tersimpan beserta harga tiket dewasa dan anak. jika kosong, akan muncul pesan tidak ada data.


### 8. <img width="1380" height="396" alt="image" src="https://github.com/user-attachments/assets/8d17cd20-85ae-44ca-89eb-402588e3ac45" />
- di case 2 ini, meminta input nama dan harga tiket, lalu menambahkannya ke daftar destinasi.


### 9. <img width="1460" height="778" alt="image" src="https://github.com/user-attachments/assets/634c0b4a-799c-483b-8b93-2e62149fe724" />
- di case 3 ini menampilkan daftar, lalu pengguna memilih destinasi untuk diperbarui (nama & harga tiket).


### 10. <img width="1496" height="612" alt="image" src="https://github.com/user-attachments/assets/2be8d42a-5434-474e-8adb-94b16ffb8317" />
- di case 4 ini menampilkan daftar, lalu pengguna memilih destinasi yang akan dihapus.


### 11. <img width="1460" height="110" alt="image" src="https://github.com/user-attachments/assets/cbe5a429-fec1-48de-8f37-fd3f485b7795" />
- di case 5 ini, program selesai.


### 12. <img width="1418" height="272" alt="image" src="https://github.com/user-attachments/assets/ecbefc91-cce5-485e-9b42-89128bde6ae8" />
- menampilkan pesan error jika pengguna memilih menu di luar pilihan yang ada.

##
## Output

### <img width="840" height="238" alt="image" src="https://github.com/user-attachments/assets/8945e9d7-0bf1-4978-837d-3a35faaeb38a" />
saat program dijalankan maka akan tampil 5 pilihan, pengguna diminta memilih nomor menu untuk menjalankan perintah yang diinginkan.

### <img width="558" height="391" alt="Tangkapan Layar 2025-09-10 pukul 10 19 23" src="https://github.com/user-attachments/assets/3322b44e-d59b-49c1-a3ae-81736cb6aaad" />
jika pengguna memilih menu nomor 1, maka akan ditampilkan daftar destinasi wisata yang sudah ke data.

### <img width="844" height="456" alt="image" src="https://github.com/user-attachments/assets/abac877d-9ed5-435d-b161-93242f32f7ad" />
jika pengguna memilih menu nomor 2, maka pengguna akan diminta untuk memasukan nama wisata, harga tiket yang akan ditambahkan.

### <img width="832" height="860" alt="image" src="https://github.com/user-attachments/assets/e84150fa-0bef-47b1-9a34-352c8adde445" />
jika pengguna memilih menu nomor 3, maka pengguna akan diminta untuk memilih nomor destinasi yang ingin di ubah, lalu memasukan nama wisata dan harga tiket yang baru.

### <img width="830" height="752" alt="image" src="https://github.com/user-attachments/assets/43446ce0-d791-4c71-a239-b6ae0f8d825e" />
jika pengguna memilih menu nomor 4, maka pengguna akan diminta untuk memilih nomor destinasi yang ingin dihapus, lalu nomor yang terpilih akan otomatis terhapus datanya.

### <img width="594" height="243" alt="Tangkapan Layar 2025-09-10 pukul 12 19 28" src="https://github.com/user-attachments/assets/c056daf3-432b-48a4-9c05-957e28899563" />
dan yang terakhir, jika pengguna memilih menu nomor 5, maka pengguna akan keluar dari program tersebut.
