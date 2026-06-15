<?php
class Database { 
    public static function connect() { 
        // 1. Koneksi awal ke MySQL Docker
        $pdo = new PDO("mysql:host=db", "root", ""); 
        
        // 2. Paksa bikin database jika belum ada, lalu gunakan
        $pdo->exec("CREATE DATABASE IF NOT EXISTS news_app;");
        $pdo->exec("USE news_app;");
        
        // 3. Paksa bikin tabel admin jika belum ada
        $pdo->exec("CREATE TABLE IF NOT EXISTS admin (
            username VARCHAR(50) PRIMARY KEY,
            password VARCHAR(255) NOT NULL,
            nama_admin VARCHAR(100) NOT NULL
        );");

        // 4. Paksa bikin tabel berita jika belum ada
        $pdo->exec("CREATE TABLE IF NOT EXISTS berita (
            id INT AUTO_INCREMENT PRIMARY KEY,
            judul_id VARCHAR(255) NOT NULL,
            judul_en VARCHAR(255) NOT NULL,
            nama_admin VARCHAR(50),
            datetime DATETIME DEFAULT CURRENT_TIMESTAMP,
            thumbnail VARCHAR(255),
            isi_id TEXT,
            isi_en TEXT,
            FOREIGN KEY (nama_admin) REFERENCES admin(username) ON DELETE SET NULL
        );");

        // 5. Otomatis buatkan akun login admin jika masih kosong
        $pdo->exec("INSERT IGNORE INTO admin (username, password, nama_admin) 
                    VALUES ('admin', 'adminDevita', 'Devita Admin');");

        return $pdo; 
    } 
}