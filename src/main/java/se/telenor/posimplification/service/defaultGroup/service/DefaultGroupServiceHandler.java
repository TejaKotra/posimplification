package se.telenor.posimplification.service.defaultGroup.service;

import se.telenor.posimplification.domain.model.ProductCatalog.ProductSpecification;
import se.telenor.posimplification.domain.model.ProductCatalog.ServiceSpecificationRef;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.service.catalog.model.ServiceSpecification;
import se.telenor.posimplification.orchestration.workflow.WorkflowActivityBase;
import se.telenor.posimplification.service.GroupProcessor;
import se.telenor.posimplification.service.OrderStatusStore;
import se.telenor.posimplification.service.client.model.ProductCatalogClientModel;
import se.telenor.posimplification.service.client.model.ServiceCatalogClientModel;
import se.telenor.posimplification.service.dataObjects.Group;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DefaultGroupServiceHandler implements GroupProcessor {

    private WorkflowActivityBase activities;

    public DefaultGroupServiceHandler(WorkflowActivityBase activities) {
        this.activities = activities;
    }

    @Override
    public void processGroup(ProductOrder productOrder, Map<String, OrderItem> itemsById, Group group, OrderStatusStore statusStore) {

    }

    public Map<String, List<ServiceSpecification>> getServiceSpecificationsPerItem(Map<String, OrderItem> itemsById, Group group, WorkflowActivityBase activities){

        Map<String, List<ServiceSpecification>> serviceSpecificationPerItem = new HashMap<>();

        for(String orderItemId : group.getOrderItemIds()){
            String productSpecificationId = itemsById.get(orderItemId).getProduct().getProductSpecification().getId();
            if(productSpecificationId==null) {
                serviceSpecificationPerItem.put(orderItemId,List.of());
                continue;
            }

            ProductSpecification productSpecification = this.getProductSpecification(productSpecificationId,activities);
            if(productSpecification==null) {
                serviceSpecificationPerItem.put(orderItemId,List.of());
                continue;
            }

            List<ServiceSpecificationRef> serviceSpecificationRefList = productSpecification.getServiceSpecifications();
            if(serviceSpecificationRefList==null){
                serviceSpecificationPerItem.put(orderItemId,List.of());
                continue;
            }
            List<ServiceSpecification> serviceSpecifications = serviceSpecificationRefList.stream()
                    .map(ServiceSpecificationRef::getId)
                    .map(id -> activities.serviceCatalogActivity
                            .getServiceSpecification(new ServiceCatalogClientModel.ServiceSpecificationGetReq(id))
                            .serviceSpecification())
                    .toList();

            serviceSpecificationPerItem.put(orderItemId,serviceSpecifications);
        }

        return serviceSpecificationPerItem;

    }

    private ProductSpecification getProductSpecification(String productSpecificationId, WorkflowActivityBase activities){
        return activities.catalogActivity
                .getProductSpecification(new ProductCatalogClientModel.ProductSpecificationReq(productSpecificationId))
                .productSpecification();
    }
}
