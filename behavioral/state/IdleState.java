package behavioral.state;

class IdleState implements VendingMachineState{

    private final VendingMachine vendingMachine;

    public IdleState (VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Money Inserted");
        vendingMachine.setState(new HasMoneyState(vendingMachine));
    }

    @Override
    public void selectItem() {
        System.out.println("Please insert money first");
    }

    @Override
    public void dispense() {
        System.out.println("Please insert money first");
    }
}
