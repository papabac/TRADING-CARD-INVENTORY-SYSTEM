package com.View.Collection;

public class DecreaseCardCountView extends IncreaseCardCountView{

    public DecreaseCardCountView(){
        super();
    }

    @Override
    public void init() {
        super.init();
        this.setPageTitle("Decrease Card Count");
    }

    public int getDecreasedCount(){
        if (!inputCount.getText().isEmpty())
            return Integer.parseInt(inputCount.getText());

        return -1;

    }

}
