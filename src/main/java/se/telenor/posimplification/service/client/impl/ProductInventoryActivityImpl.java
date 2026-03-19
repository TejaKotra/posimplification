package se.telenor.posimplification.service.client.impl;

import io.temporal.spring.boot.ActivityImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.logstash.logback.argument.StructuredArguments;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductInventory.Product;
import se.telenor.posimplification.exception.EntityNotFoundServerException;
import se.telenor.posimplification.integration.client.ProductInventoryClient;
import se.telenor.posimplification.service.client.ProductInventoryActivity;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductCreateReq;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductGetReq;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductPatchReq;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductRes;
import se.telenor.posimplification.service.defaultGroup.product.DefaultAddProductInventoryRequestBuilder;

import java.util.Optional;

@Slf4j
@Component
@ActivityImpl
@RequiredArgsConstructor
public class ProductInventoryActivityImpl implements ProductInventoryActivity {

    private final DefaultAddProductInventoryRequestBuilder defaultAddProductInventoryRequestBuilder;
    private final ProductInventoryClient productInventoryClient;
    private static final String PRODUCT = "product";

    @Override
    public ProductRes getProduct(ProductGetReq productGetReq) {
        String productId = productGetReq.productId();
        validateProductRequest(productId);
        return callProductInventoryGet(productId);
    }

    @Override
    public ProductRes createProduct(ProductCreateReq productCreateReq) {
        Product product = defaultAddProductInventoryRequestBuilder.createProductRequest(productCreateReq);

        if (null == product) {
            return new ProductRes(null);
        }

        return callProductInventoryCreate(product);
    }

    @Override
    public ProductRes patchProduct(ProductPatchReq productCreateReq) {
        return callProductInventoryPatch(productCreateReq.product());
    }

    private ProductRes callProductInventoryPatch(Product productReq) {
        Product product = productInventoryClient.patchProduct(productReq).orElseThrow(() -> {
            log.error("Failed to patch product in product inventory product: [{}]", StructuredArguments.kv(PRODUCT, productReq));
            return new EntityNotFoundServerException("No product updated after a patch in product inventory");
        });


        if (null == product.getId()) {
            log.error("Failed to patch product in product inventory product: [{}]", StructuredArguments.kv(PRODUCT, product));
            throw new EntityNotFoundServerException("No product updated after a patch in product inventory");
        }

        log.info("Product was patched in product inventory: [{}]", StructuredArguments.kv("productId", product.getId()));
        return new ProductRes(product);
    }

    private static void validateProductRequest(String productId) {
        if (null == productId) {
            log.error("Product id is missing in the request: [{}]", StructuredArguments.kv(PRODUCT, productId));
            throw new IllegalArgumentException("Product id is required to get product from product inventory");
        }
    }

    private ProductRes callProductInventoryCreate(Product product) {
        Product createdProduct = productInventoryClient.createProduct(product).orElseGet(() -> {
            log.error("Failed to create product in product inventory for product: [{}]",
                    StructuredArguments.kv(PRODUCT, product));
            return null;
        });

        return new ProductRes(createdProduct);
    }

    private ProductRes callProductInventoryGet(String productId) {
        Optional<Product> productOpt = productInventoryClient.getProductFromInventory(productId);

        if (productOpt.isEmpty()) {
            log.warn("No product found in product inventory for id: [{}]", StructuredArguments.kv("productId", productId));
        }

        return new ProductRes(productOpt.orElse(null));
    }
}