import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int jumlahLagu = Integer.parseInt(sc.nextLine());
        
        Deque<String> queue = new ArrayDeque<>();
        
        for(int i = 0; i<jumlahLagu; i++){
            queue.addLast(sc.nextLine());
        }
        
        int jumlahPerintah = Integer.parseInt(sc.nextLine());
        
       Stack<String> riwayat = new Stack<>();
        
        for(int i = 0; i<jumlahPerintah; i++){
            String command = sc.nextLine();
            
            switch (command){
                case "PLAY":
                    if(queue.isEmpty()){
                        System.out.println("Playlist habis");
                    } else {
                        String lagu = queue.pollFirst();
                        System.out.println(lagu);
                        riwayat.push(lagu);
                    }
                    break;
                case "SKIP":
                    if(queue.isEmpty()){
                        System.out.println("Palylist habis");
                    } else{
                        queue.pollFirst();
                    }
                    break;
                case "BACK":
                    if(riwayat.isEmpty()){
                        System.out.println("Tidak ada riwayat");
                    } else {
                        String lagu = riwayat.pop();
                        System.out.println(lagu);
                        queue.addFirst(lagu);
                    }
                    break;
                case "PEEK_NEXT":
                    if(riwayat.isEmpty()){
                        System.out.println("Queue kosong");
                    }else{
                        System.out.println(queue.peekFirst());
                    }
                    break;
                        
                        
                case "PEEK_LAST":
                    if(riwayat.isEmpty()){
                        System.out.println("Belum ada riwayat");
                    }else{
                         System.out.println(riwayat.peek());
                    }
                    break;
               
            }
        }
        sc.close();
    }
}