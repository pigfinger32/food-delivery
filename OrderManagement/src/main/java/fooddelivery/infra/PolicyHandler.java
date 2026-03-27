package fooddelivery.infra;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import fooddelivery.config.kafka.KafkaProcessor;
import fooddelivery.domain.*;
import javax.naming.NameParser;
import javax.naming.NameParser;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

//<<< Clean Arch / Inbound Adaptor
@Service
@Transactional
public class PolicyHandler {

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    OrderStatusHistoryRepository orderStatusHistoryRepository;

    @StreamListener(KafkaProcessor.INPUT)
    public void whatever(@Payload String eventString) {}

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderCompleted'"
    )
    public void wheneverOrderCompleted_RecordHistoryOnOrderCompleted(
        @Payload OrderCompleted orderCompleted
    ) {
        OrderCompleted event = orderCompleted;
        System.out.println(
            "\n\n##### listener RecordHistoryOnOrderCompleted : " +
            orderCompleted +
            "\n\n"
        );

        // Comments //
        //주문이 최종 완료 상태로 변경되면 해당 상태 변화를 이력 관리 애그리거트에 기록하여 추적성을 확보합니다.

        // Sample Logic //
        OrderStatusHistory.recordHistoryOnOrderCompleted(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='DeliveryCompleted'"
    )
    public void wheneverDeliveryCompleted_FinalizeOrderPolicy(
        @Payload DeliveryCompleted deliveryCompleted
    ) {
        DeliveryCompleted event = deliveryCompleted;
        System.out.println(
            "\n\n##### listener FinalizeOrderPolicy : " +
            deliveryCompleted +
            "\n\n"
        );

        // Comments //
        //배달 관리 서비스에서 배달 완료가 확인되면, 주문 관리 서비스의 주문 상태를 최종 완료로 갱신합니다.

        // Sample Logic //
        Order.finalizeOrderPolicy(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderStatusUpdated'"
    )
    public void wheneverOrderStatusUpdated_RecordStatusHistoryPolicy(
        @Payload OrderStatusUpdated orderStatusUpdated
    ) {
        OrderStatusUpdated event = orderStatusUpdated;
        System.out.println(
            "\n\n##### listener RecordStatusHistoryPolicy : " +
            orderStatusUpdated +
            "\n\n"
        );

        // Comments //
        //주문의 상태가 변경될 때마다 해당 이력을 별도의 이력 관리 애그리거트에 기록하여 추적성을 확보합니다.

        // Sample Logic //
        OrderStatusHistory.recordStatusHistoryPolicy(event);
    }
}
//>>> Clean Arch / Inbound Adaptor
