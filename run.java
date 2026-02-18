import java.util.Scanner;

public class run {
    // Banner pembuka, silakan manfaatkan variabel ini untuk menampilkan banner di awal dan di akhir program
    private static final String BANNER = " ________  ___  ___  ________  ___  ___  ________  ________      \n" + //
                "|\\   __  \\|\\  \\|\\  \\|\\   __  \\|\\  \\|\\  \\|\\   __  \\|\\   ___  \\    \n" + //
                "\\ \\  \\|\\ /\\ \\  \\\\\\  \\ \\  \\|\\  \\ \\  \\\\\\  \\ \\  \\|\\  \\ \\  \\\\ \\  \\   \n" + //
                " \\ \\   __  \\ \\  \\\\\\  \\ \\   _  _\\ \\   __  \\ \\   __  \\ \\  \\\\ \\  \\  \n" + //
                "  \\ \\  \\|\\  \\ \\  \\\\\\  \\ \\  \\\\  \\\\ \\  \\ \\  \\ \\  \\ \\  \\ \\  \\\\ \\  \\ \n" + //
                "   \\ \\_______\\ \\_______\\ \\__\\\\ _\\\\ \\__\\ \\__\\ \\__\\ \\__\\ \\__\\\\ \\__\\\n" + //
                "    \\|_______|\\|_______|\\|__|\\|__|\\|__|\\|__|\\|__|\\|__|\\|__| \\|__|\n" + //
                "                                                                 \n" + //
                "                                                                 \n" + //
                "                                                                 \n" + //
                " ________  ___  ___  _______   ________  _________               \n" + //
                "|\\   __  \\|\\  \\|\\  \\|\\  ___ \\ |\\   ____\\|\\___   ___\\             \n" + //
                "\\ \\  \\|\\  \\ \\  \\\\\\  \\ \\   __/|\\ \\  \\___|\\|___ \\  \\_|             \n" + //
                " \\ \\  \\\\\\  \\ \\  \\\\\\  \\ \\  \\_|/_\\ \\_____  \\   \\ \\  \\              \n" + //
                "  \\ \\  \\\\\\  \\ \\  \\\\\\  \\ \\  \\_|\\ \\|____|\\  \\   \\ \\  \\             \n" + //
                "   \\ \\_____  \\ \\_______\\ \\_______\\____\\_\\  \\   \\ \\__\\            \n" + //
                "    \\|___| \\__\\|_______|\\|_______|\\_________\\   \\|__|            \n" + //
                "          \\|__|                  \\|_________|                    ";                    
    private static final String STUDENT_NAME = "Sekar Jingga Arrum Pinasti";
    private static final String STUDENT_ID = "2506653746"; // Scanner untuk input, silakan manfaatkan variabel ini untuk mengambil input dari user

    // Penanda atribut, silakan manfaatkan variabel ini untuk menandai atribut di dalam data
    // Atribut yang sama
    private static final char NAME_IDENTIFIER = '!';
    private static final char STATUS_IDENTIFIER = '@';
    private static final char EXP_IDENTIFIER = '#';

    // Atribut khusus quest
    private static int questId = 1;
    private static final char REWARD_IDENTIFIER = '$';
    private static final char DESC_IDENTIFIER = '%';
    private static final char DIFFICULTY_IDENTIFIER = '^';

    // Atribut khusus pengembara
    private static int travelerId = 1;
    private static final char LEVEL_IDENTIFIER = '$';

    private static final int MAX_EXP = 1_310_720_000;

    // Scanner untuk input, silakan manfaatkan variabel ini untuk mengambil input dari user
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        // TODO: Tampilkan banner
        System.out.println(BANNER);
        System.out.println("Selamat datang di BurhanQuest!");
        System.out.println("Dibuat oleh: " + STUDENT_NAME + " - " + STUDENT_ID);
        System.out.println("Mari kita mulai dengan membuat sejumlah data quest dan pengembara.");

        // TODO: Seeding data quest dan pengembara
        int questCount, travelerCount;
        boolean invalidInput = true;

       // TODO: Input banyak quest dan pengembara
        while (invalidInput) {
            System.out.print("Silakan masukkan banyak quest yang ingin didaftarkan: ");
            String questCountInput = input.nextLine();
            // TODO: Validasi input jumlah quest
            if (questCountInput.matches("^[a-zA-Z0-9]+$")) {
                int questInteger = Integer.parseInt(questCountInput);
                invalidInput = false;
            }
            else {
                System.out.println("Input tidak valid. Harap masukkan bilangan bulat nonnegatif.");
            }
        } 
        
        // TODO: Input jumlah pengembara
        invalidInput = true;
        while (invalidInput) {
            System.out.print("Silakan masukkan banyak pengembara yang ingin didaftarkan: ");
            String travelerCountInput = input.nextLine();
            // TODO: Validasi input jumlah pengembara
            if (travelerCountInput.matches("^[a-zA-Z0-9]+$")) {
                int travelerInteger = Integer.parseInt(travelerCountInput);
                invalidInput = false;
            }
            else {
            System.out.println("Input tidak valid. Harap masukkan bilangan bulat nonnegatif.");
            }
            
        System.out.println();

        }
    }

}