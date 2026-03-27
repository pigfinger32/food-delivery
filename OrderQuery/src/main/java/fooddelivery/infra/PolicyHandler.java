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
    OrderViewRepository orderViewRepository;

    @Autowired
    PaymentViewRepository paymentViewRepository;

    @Autowired
    CookingViewRepository cookingViewRepository;

    @Autowired
    DeliveryViewRepository deliveryViewRepository;

    @StreamListener(KafkaProcessor.INPUT)
    public void whatever(@Payload String eventString) {}

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='DeliveryStarted'"
    )
    public void wheneverDeliveryStarted_SyncDeliveryStartedToQuery(
        @Payload DeliveryStarted deliveryStarted
    ) {
        DeliveryStarted event = deliveryStarted;
        System.out.println(
            "\n\n##### listener SyncDeliveryStartedToQuery : " +
            deliveryStarted +
            "\n\n"
        );

        // Comments //
        //배달이 시작되었을 때 주문 통합 조회 컨텍스트의 읽기 모델을 갱신하여 고객이 실시간 배달 상태를 확인할 수 있도록 합니다.

        // Sample Logic //
        DeliveryView.syncDeliveryStartedToQuery(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='CookFinished'"
    )
    public void wheneverCookFinished_SyncCookFinishedToView(
        @Payload CookFinished cookFinished
    ) {
        CookFinished event = cookFinished;
        System.out.println(
            "\n\n##### listener SyncCookFinishedToView : " +
            cookFinished +
            "\n\n"
        );

        // Comments //
        //요리 완료 이벤트를 주문 통합 조회 서비스의 읽기 모델에 반영합니다.

        // Sample Logic //
        CookingView.syncCookFinishedToView(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='DeliveryCompleted'"
    )
    public void wheneverDeliveryCompleted_SyncDeliveryCompletedToQuery(
        @Payload DeliveryCompleted deliveryCompleted
    ) {
        DeliveryCompleted event = deliveryCompleted;
        System.out.println(
            "\n\n##### listener SyncDeliveryCompletedToQuery : " +
            deliveryCompleted +
            "\n\n"
        );

        // Comments //
        //배달이 완료되었을 때 통합 조회 컨텍스트의 배달 및 주문 상태 뷰를 동시에 갱신하여 데이터 일관성을 유지합니다.

        // Sample Logic //
        DeliveryView.syncDeliveryCompletedToQuery(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderCompleted'"
    )
    public void wheneverOrderCompleted_SyncOrderCompletedToView(
        @Payload OrderCompleted orderCompleted
    ) {
        OrderCompleted event = orderCompleted;
        System.out.println(
            "\n\n##### listener SyncOrderCompletedToView : " +
            orderCompleted +
            "\n\n"
        );

        // Comments //
        //주문이 최종 완료되면 통합 조회를 위해 OrderView에 상태를 반영합니다.

        // Sample Logic //
        OrderView.syncOrderCompletedToView(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderCancelled'"
    )
    public void wheneverOrderCancelled_SyncOrderCancelledToView(
        @Payload OrderCancelled orderCancelled
    ) {
        OrderCancelled event = orderCancelled;
        System.out.println(
            "\n\n##### listener SyncOrderCancelledToView : " +
            orderCancelled +
            "\n\n"
        );

        // Comments //
        //주문이 취소되면 통합 조회를 위해 OrderView에 상태를 반영합니다.

        // Sample Logic //
        OrderView.syncOrderCancelledToView(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderAccepted'"
    )
    public void wheneverOrderAccepted_SyncOrderAcceptedToView(
        @Payload OrderAccepted orderAccepted
    ) {
        OrderAccepted event = orderAccepted;
        System.out.println(
            "\n\n##### listener SyncOrderAcceptedToView : " +
            orderAccepted +
            "\n\n"
        );

        // Comments //
        //상점의 주문 수락 이벤트를 주문 통합 조회 서비스의 읽기 모델에 반영합니다.

        // Sample Logic //
        CookingView.syncOrderAcceptedToView(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderPlaced'"
    )
    public void wheneverOrderPlaced_PaymentRequestPolicy(
        @Payload OrderPlaced orderPlaced
    ) {
        OrderPlaced event = orderPlaced;
        System.out.println(
            "\n\n##### listener PaymentRequestPolicy : " + orderPlaced + "\n\n"
        );

        // Comments //
        //고객이 주문을 생성하면 결제 시스템을 통해 결제 승인 프로세스를 즉시 시작합니다.

        // Sample Logic //
        PaymentView.paymentRequestPolicy(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderPlaced'"
    )
    public void wheneverOrderPlaced_SyncOrderViewPolicy(
        @Payload OrderPlaced orderPlaced
    ) {
        OrderPlaced event = orderPlaced;
        System.out.println(
            "\n\n##### listener SyncOrderViewPolicy : " + orderPlaced + "\n\n"
        );

        // Comments //
        //주문 관리에서 발생하는 주요 이벤트를 주문 통합 조회 서비스(CQRS)에 반영하여 고객에게 실시간 상태를 제공합니다.

        // Sample Logic //
        OrderView.syncOrderViewPolicy(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='CookStarted'"
    )
    public void wheneverCookStarted_SyncCookStartedToView(
        @Payload CookStarted cookStarted
    ) {
        CookStarted event = cookStarted;
        System.out.println(
            "\n\n##### listener SyncCookStartedToView : " + cookStarted + "\n\n"
        );

        // Comments //
        //요리 시작 이벤트를 주문 통합 조회 서비스의 읽기 모델에 반영합니다.

        // Sample Logic //
        CookingView.syncCookStartedToView(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderCancelled'"
    )
    public void wheneverOrderCancelled_RefundRequestPolicy(
        @Payload OrderCancelled orderCancelled
    ) {
        OrderCancelled event = orderCancelled;
        System.out.println(
            "\n\n##### listener RefundRequestPolicy : " +
            orderCancelled +
            "\n\n"
        );

        // Comments //
        //고객이 요리 시작 전 주문을 취소하면, 이미 처리된 결제 건에 대해 환불을 요청합니다.

        // Sample Logic //
        PaymentView.refundRequestPolicy(event);
    }
}
//>>> Clean Arch / Inbound Adaptor
