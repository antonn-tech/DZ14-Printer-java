public class SmartPrinter implements Printer {

    // СТАТИЧНИЙ ВНУТРІШНІЙ КЛАС (Пункт 2 завдання)
    public static class Message {
        private String text;
        private String sender;

        // Конструктор для всіх параметрів
        public Message(String text, String sender) {
            this.text = text;
            this.sender = sender;
        }

        // Геттери та сеттери
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public String getSender() { return sender; }
        public void setSender(String sender) { this.sender = sender; }
    }

    // РЕАЛІЗАЦІЯ МЕТОДУ PRINT (Пункт 3 завдання)
    @Override
    public void print(Message message) {
        // Перевірка на абсолютно пусте повідомлення (Анонімний клас)
        if (message.getText() == null && message.getSender() == null) {
            new Printer() { // Створення анонімного класу
                @Override
                public void print(Message msg) {
                    System.out.println("Опрацьовується пусте повідомлення від анонімного користувача...");
                }
            }.print(message);
            return;
        }

        // Логіка звичайного друку
        if (message.getSender() == null || message.getSender().isEmpty()) {
            System.out.println("Анонімний користувач відправив повідомлення: " + message.getText());
        } else {
            System.out.println("Користувач " + message.getSender() + " відправив повідомлення: " + message.getText());
        }
    }
}