void main() {
    System.out.println("Виконав: Антон");
    System.out.println("-----------------------------------");

    SmartPrinter printer = new SmartPrinter();

    // 1. Повідомлення з відправником
    SmartPrinter.Message msg1 = new SmartPrinter.Message("Привіт, як справи?", "Антон");
    printer.print(msg1);

    // 2. Повідомлення без відправника
    SmartPrinter.Message msg2 = new SmartPrinter.Message("Це секретне повідомлення", null);
    printer.print(msg2);

    // 3. Пусте повідомлення (тригер анонімного класу)
    SmartPrinter.Message msg3 = new SmartPrinter.Message(null, null);
    printer.print(msg3);
}