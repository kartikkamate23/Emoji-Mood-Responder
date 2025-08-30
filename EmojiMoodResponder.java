import java.util.Scanner;

public class EmojiMoodResponder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("Welcome to Emoji Mood Responder!");
        System.out.println("Type your mood (happy, sad, angry, tired, excited) or type 'exit' to quit.");

        while (true) {
            System.out.print("\nHow are you feeling? ");
            input = scanner.nextLine().trim().toLowerCase();

            // Exit condition
            if (input.equals("exit")) {
                System.out.println("Goodbye! Take care 😊 (bye)");
                break;
            }

            // Respond to moods
            switch (input) {
                case "happy":
                    System.out.println("😊 (happy) You seem cheerful!");
                    break;
                case "sad":
                    System.out.println("😢 (sad) Cheer up! Here's a virtual hug 🤗");
                    break;
                case "angry":
                    System.out.println("😡 (angry) Take a deep breath 😮‍💨");
                    break;
                case "tired":
                    System.out.println("😴 (tired) Get some rest 🛌");
                    break;
                case "excited":
                    System.out.println("🎉 (excited) Let's celebrate! 🥳");
                    break;
                default:
                    System.out.println("🤔 (unknown) Hmm... I don't recognize that mood. Try happy, sad, angry, tired, or excited.");
            }
        }

        scanner.close();
    }
}
