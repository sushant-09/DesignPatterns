package behavioral.state;

import java.util.Objects;

public class VendingMachine {

    private VendingMachineState state;

    public VendingMachine(){
        this.state = new IdleState(this);
    }

    void setState(VendingMachineState state){
        this.state = Objects.requireNonNull(state);
    }

    public void insertMoney(){
        state.insertMoney();
    }

    public void selectItem(){
        state.selectItem();
    }

    public void dispense(){
        state.dispense();
    }

}
