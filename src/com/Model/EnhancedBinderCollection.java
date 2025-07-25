package com.Model;
import java.util.ArrayList;

public class EnhancedBinderCollection extends BinderCollection{

    private ArrayList<SellableBinder> sellableBinders;

    EnhancedBinderCollection(){
        super();
        sellableBinders = new ArrayList<SellableBinder>();
    }

}
