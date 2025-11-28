import java.util.Scanner;

public class Main {

    public static void printInfo(){
        System.out.println("==========================================");
        System.out.println("Выберите операцию и введите её номер:");
        System.out.println("1. Добавить новый доход");
        System.out.println("2. Добавить новый расход");
        System.out.println("3. Выбрать систему налогообложения");
        System.out.println("==========================================");
    }


    public static int getTaxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }

    public static int getTaxEarnings(int earnings) {
        int tax = earnings * 6 / 100;
        return tax;
    }

    public static void taxPrintDiff(int currentTax, int otherTax){
        int diff = otherTax - currentTax;
        System.out.println("Ваш налог составит " + currentTax + " рублей");
        System.out.println("Налог на другой системе составит: " + otherTax + " рублей");
        System.out.println("Экономия: " + diff  + " рублей");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int earnings = 0;
        int spendings = 0;

        while(true){
            printInfo();
            String input = scanner.nextLine();
            if (input.equals("end")){
                System.out.println("Работа программы завершена!");
                break;
            }
            String moneyStr = "";
            int money = 0;
            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    moneyStr = scanner.nextLine();
                    money = Integer.parseInt(moneyStr);
                    earnings += money;
                    break;
                case 2:
                    System.out.println("Введите сумму расходов:");
                    moneyStr = scanner.nextLine();
                    money = Integer.parseInt(moneyStr);
                    spendings += money;
                    break;
                case 3:

                    int taxEarnings = getTaxEarnings(earnings);
                    int taxEarningsMinusSpendings = getTaxEarningsMinusSpendings(earnings,spendings);

                    if (taxEarnings < taxEarningsMinusSpendings) {
                        System.out.println("Мы сооветуем Вам выбрать УСН доходы ");
                        taxPrintDiff(taxEarnings,taxEarningsMinusSpendings);
                    } else if (taxEarnings > taxEarningsMinusSpendings) {
                        System.out.println("Мы сооветуем Вам выбрать УСН доходы минус расходы ");
                        taxPrintDiff(taxEarningsMinusSpendings,taxEarnings);
                    } else {
                        System.out.println("Можете выбрать любую систему налогообложения");
                        System.out.println("Ваш налог составит " + taxEarnings + " рублей");
                    }
                    break;
                default:
                    System.out.println("Такой операции нет");
            }

        }
    }
}