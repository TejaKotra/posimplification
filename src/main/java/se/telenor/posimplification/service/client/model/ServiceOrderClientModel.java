package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.service.ordering.ServiceOrder;
import se.telenor.posimplification.domain.model.service.ordering.ServiceOrderIdResponse;
import se.telenor.posimplification.domain.model.service.ordering.ServiceOrderResponseForFixed;

public interface ServiceOrderClientModel {

    record ServiceOrderCreateReq(ServiceOrder serviceOrder){}
    record ServiceOrderCreateRes(ServiceOrderIdResponse serviceOrderIdResponse){}
    record ServiceOrderGetReq(String serviceOrderId){}
    record ServiceOrderGetRes(ServiceOrder serviceOrder){}
    record ServiceOrderCreateFixedReq(ServiceOrder serviceOrder){}
    record ServiceOrderCreateFixedRes(ServiceOrderResponseForFixed serviceOrderResponseForFixed){}
}
