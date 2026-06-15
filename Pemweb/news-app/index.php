<?php
// ==========================================
// 1. CONFIG & CORE MVC
// ==========================================
class Database { 
    public static function connect() { 
        // 1. Konek ke MySQL internal Docker
        $pdo = new PDO("mysql:host=db", "root", ""); 
        
        // 2. Buat database news_app otomatis di dalam Docker jika belum ada
        $pdo->exec("CREATE DATABASE IF NOT EXISTS news_app;");
        $pdo->exec("USE news_app;");
        
        // 3. Buat tabel admin otomatis jika belum ada
        $pdo->exec("CREATE TABLE IF NOT EXISTS admin (
            username VARCHAR(50) PRIMARY KEY,
            password VARCHAR(255) NOT NULL,
            nama_admin VARCHAR(100) NOT NULL
        );");

        // 4. Buat tabel berita otomatis jika belum ada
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

        // 5. Masukkan akun admin otomatis biar bisa langsung kamu pakai login
        $pdo->exec("INSERT IGNORE INTO admin (username, password, nama_admin) 
                    VALUES ('admin', 'adminDevita', 'Devita Adhani');");

        return $pdo; 
    } 
}

class Model { 
    protected $db; 
    public function __construct() { 
        $this->db = Database::connect(); 
    } 
}

class Controller { 
    public function view($file, $data = []) { 
        extract($data); 
        require "views/$file.php"; 
    } 
}

// ==========================================
// 2. MODELS
// ==========================================
class Berita extends Model { 
    public function all() { 
        return $this->db->query("SELECT * FROM berita ORDER BY datetime DESC")->fetchAll(PDO::FETCH_ASSOC); 
    } 
    public function find($id) { 
        $stmt = $this->db->prepare("SELECT * FROM berita WHERE id=?"); 
        $stmt->execute([$id]); 
        return $stmt->fetch(PDO::FETCH_ASSOC); 
    } 
    public function create($data) { 
        $sql = "INSERT INTO berita (judul_id, judul_en, nama_admin, datetime, thumbnail, isi_id, isi_en) VALUES (?, ?, ?, NOW(), ?, ?, ?)"; 
        return $this->db->prepare($sql)->execute([ 
            $data['judul_id'], 
            $data['judul_en'], 
            $_SESSION['admin'], 
            $data['thumbnail'], 
            $data['isi_id'], 
            $data['isi_en'] 
        ]); 
    } 
    public function update($id, $data) { 
        $sql = "UPDATE berita SET judul_id=?, judul_en=?, thumbnail=?, isi_id=?, isi_en=? WHERE id=?"; 
        return $this->db->prepare($sql)->execute([ 
            $data['judul_id'], 
            $data['judul_en'], 
            $data['thumbnail'], 
            $data['isi_id'], 
            $data['isi_en'], 
            $id 
        ]); 
    } 
    public function delete($id) { 
        return $this->db->prepare("DELETE FROM berita WHERE id=?")->execute([$id]); 
    } 
}

class Admin extends Model { 
    public function login($username, $password) { 
        $stmt = $this->db->prepare("SELECT * FROM admin WHERE username=?"); 
        $stmt->execute([$username]); 
        $user = $stmt->fetch(PDO::FETCH_ASSOC); 
        if ($user && $password == $user['password']) { 
            return $user; 
        } 
        return false; 
    } 
}

// ==========================================
// 3. CONTROLLERS
// ==========================================
class HomeController extends Controller { 
    public function index() { 
        $model = new Berita(); 
        $data['berita'] = $model->all(); 
        $lang = $_COOKIE['lang'] ?? 'id'; 
        $this->view('home', ['berita' => $data['berita'], 'lang' => $lang]); 
    } 
    public function setLang() { 
        setcookie("lang", $_GET['lang'], time()+3600); 
        header("Location: index.php"); 
    } 
}

class AuthController extends Controller { 
    public function login() { 
        if ($_SERVER['REQUEST_METHOD'] == 'POST') { 
            $admin = (new Admin())->login($_POST['username'], $_POST['password']); 
            if ($admin) { 
                session_start(); 
                $_SESSION['admin'] = $admin['nama_admin']; 
                header("Location: index.php?action=dashboard"); 
                exit();
            } 
        } 
        $this->view('login'); 
    } 
    public function logout() { 
        session_start(); 
        session_destroy(); 
        header("Location: index.php"); 
        exit();
    } 
}

class BeritaController extends Controller { 
    private function checkAuth() { 
        if (session_status() === PHP_SESSION_NONE) {
            session_start();
        }
        if (!isset($_SESSION['admin'])) { 
            header("Location: index.php?action=login"); 
            exit();
        } 
    } 
    public function dashboard() { 
        $this->checkAuth(); 
        $data['berita'] = (new Berita())->all(); 
        $this->view('dashboard', $data); 
    } 
    public function create() { 
        $this->checkAuth(); 
        if ($_POST) { 
            (new Berita())->create($_POST); 
            header("Location: index.php?action=dashboard"); 
            exit();
        } 
        $this->view('form'); 
    } 
    public function edit() { 
        $this->checkAuth(); 
        $model = new Berita(); 
        if ($_POST) { 
            $model->update($_GET['id'], $_POST); 
            header("Location: index.php?action=dashboard"); 
            exit();
        } 
        $data['b'] = $model->find($_GET['id']); 
        $this->view('form', $data); 
    } 
    public function delete() { 
        $this->checkAuth(); 
        (new Berita())->delete($_GET['id']); 
        header("Location: index.php?action=dashboard"); 
        exit();
    } 
}

// ==========================================
// 4. ROUTING SYSTEM (Sistem Navigasi)
// ==========================================
$action = $_GET['action'] ?? 'home';

switch ($action) {
    case 'login': 
        (new AuthController())->login(); 
        break;
    case 'logout': 
        (new AuthController())->logout(); 
        break;
    case 'dashboard': 
        (new BeritaController())->dashboard(); 
        break;
    case 'create': 
        (new BeritaController())->create(); 
        break;
    case 'edit': 
        (new BeritaController())->edit(); 
        break;
    case 'delete': 
        (new BeritaController())->delete(); 
        break;
    case 'setLang': 
        (new HomeController())->setLang(); 
        break;
    default: 
        (new HomeController())->index(); 
        break;
}
