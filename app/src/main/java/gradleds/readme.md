1. LinkedList membutuhkan head variable karena head variable berfungsi sebagai titik referensi awal atau bisa juga disebut pintu masuk. Tanpa variable head, program tidak akan tahu dimana titik awal.

2. Setiap node menyimpan refrence selanjutnya agar node tersebut mengetahui "lokasi" tujuan selanjutnya. Reference berfungsi sebagai alamat untuk ke node selanjutnya.

3. Karena saat pembuatan elemen(node) baru pada linked list, node tersebut akan disetel ke reference head sebelumnya, sehingga membuat new insertion element at beginning menjadi lebih mudah karena tinggal setel referencenya ke head sebelumnya O(1). Sedangkan, berbeda dengan array yang mengharuskan array membuat "tempat" kosong di awal, lalu menggeser semua elemen ke samping sehingga membuatnya menjadi lebih lambat dari LinkedList O(n).

4. membuat node data baru menunjuk ke head node sebelumnya. Misal, kita memasukkan data baru yaitu 5.
        5, null <-- data baru

        alamat
         |
         head     1       2
        10,1 -> 20,2 -> 30,null

        newNode.next = head;
        membuat node baru yang dibentuk menunjuk ke pointer selanjutnya, yaitu head dari linkedlist (1).

        head = newNode;
        ini membuat data baru menjadi head yang baru. Sehingga data 5 menjadi head baru.

5. while (current.next != null) artinya selama node selanjutnya bukan null, maka prosesnya akan terus dilanjutkan.
    Berbeda dengan, while (curent != null) yang artinya selama node saat ini bukan null, maka prosesnya akan terus berlanjut.

6. Array, karena array mengakses elemen based of index. Berbeda dengan Linked List yang harus menelusuri semua datanya dari awal sampai menemukan data yang dicari.

7. Linked List, karena sisa membuat node baru yang mengandung data baru lalu menunjuk adress ke head sebelumnya O(1).

8. Karena Linked List menyimpan data dan adress sehingga menggunakan lebih banyak memori dari pada Array. 