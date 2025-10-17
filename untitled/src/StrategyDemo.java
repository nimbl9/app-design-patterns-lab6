package patterns.strategy;

import java.util.Scanner;
import java.text.DecimalFormat;

interface IShippingStrategy {
    double calculateShippingCost(double weight, double distance);
}

class StandardShippingStrategy implements IShippingStrategy {
    public double calculateShippingCost(double weight, double distance) {
        return weight * 0.5 + distance * 0.1;
    }
}

class ExpressShippingStrategy implements IShippingStrategy {
    public double calculateShippingCost(double weight, double distance) {
        return (weight * 0.75 + distance * 0.2) + 10.0;
    }
}

class InternationalShippingStrategy implements IShippingStrategy {
    public double calculateShippingCost(double weight, double distance) {
        return weight * 1.0 + distance * 0.5 + 15.0;
    }
}

class NightShippingStrategy implements IShippingStrategy {
    public double calculateShippingCost(double weight, double distance) {
        return (weight * 0.6 + distance * 0.15) + 8.0;
    }
}

class DeliveryContext {
    private IShippingStrategy shippingStrategy;

    public void setShippingStrategy(IShippingStrategy strategy) {
        this.shippingStrategy = strategy;
    }

    public double calculateCost(double weight, double distance) {
        if (shippingStrategy == null) {
            throw new IllegalStateException("стратегия доставки не установлена");
        }
        return shippingStrategy.calculateShippingCost(weight, distance);
    }
}

public class StrategyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DeliveryContext ctx = new DeliveryContext();
        DecimalFormat df = new DecimalFormat("#0.00");

        System.out.println("========================");
        System.out.println("выберите тип доставки:");
        System.out.println("1 - стандартная");
        System.out.println("2 - экспресс");
        System.out.println("3 - международная");
        System.out.println("4 - ночная");
        System.out.print("> ");
        String choice = sc.nextLine().trim();

        switch (choice) {
            case "1" -> ctx.setShippingStrategy(new StandardShippingStrategy());
            case "2" -> ctx.setShippingStrategy(new ExpressShippingStrategy());
            case "3" -> ctx.setShippingStrategy(new InternationalShippingStrategy());
            case "4" -> ctx.setShippingStrategy(new NightShippingStrategy());
            default -> {
                System.out.println("========================");
                System.out.println("неверный выбор");
                return;
            }
        }

        try {
            System.out.println("========================");
            System.out.print("введите вес посылки (кг): ");
            String wStr = sc.nextLine().trim();
            double weight = Double.parseDouble(wStr);

            System.out.print("введите расстояние доставки (км): ");
            String dStr = sc.nextLine().trim();
            double distance = Double.parseDouble(dStr);

            if (weight < 0 || distance < 0) {
                System.out.println("========================");
                System.out.println("входные данные не должны быть отрицательными");
                return;
            }

            double cost = ctx.calculateCost(weight, distance);
            System.out.println("========================");
            System.out.println("стоимость доставки: " + df.format(cost) + "₸");
            System.out.println("========================");
        } catch (NumberFormatException ex) {
            System.out.println("========================");
            System.out.println("некорректный ввод чисел");
        } catch (Exception ex) {
            System.out.println("========================");
            System.out.println("ошибка: " + ex.getMessage());
        }
    }
}