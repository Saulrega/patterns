package patterns.architectural.presentationmodel.view;

import patterns.architectural.presentationmodel.pm.ProductoPM;

public class ProductoView {
    public void render(ProductoPM pm) {
        System.out.println(pm);
    }
}
