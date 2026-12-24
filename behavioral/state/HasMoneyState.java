package behavioral.state;

class HasMoneyState implements VendingMachineState {

    private final VendingMachine vendingMachine;

    public HasMoneyState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }
    @Override
    public void insertMoney() {
        System.out.println("Money is already inserted");
    }

    @Override
    public void selectItem() {
        System.out.println("Item selected");
        vendingMachine.setState(new DispensingState(vendingMachine));
    }

    @Override
    public void dispense() {
        System.out.println("Please select an item first");
    }
}
