package se.telenor.posimplification.service.client;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductCreateReq;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductGetReq;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductPatchReq;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductRes;

@ActivityInterface
public interface ProductInventoryActivity {

    @ActivityMethod
    ProductRes getProduct(ProductGetReq productGetReq);

    @ActivityMethod
    ProductRes createProduct(ProductCreateReq product);

    @ActivityMethod
    ProductRes patchProduct(ProductPatchReq product);

}