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
    CookingOrderRepository cookingOrderRepository;

    @Autowired
    CookingProcessRepository cookingProcessRepository;

    @StreamListener(KafkaProcessor.INPUT)
    public void whatever(@Payload String eventString) {}

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='PaymentApproved'"
    )
    public void wheneverPaymentApproved_HandlePaymentApproval(
        @Payload PaymentApproved paymentApproved
    ) {
        PaymentApproved event = paymentApproved;
        System.out.println(
            "\n\n##### listener HandlePaymentApproval : " +
            paymentApproved +
            "\n\n"
        );

        // Comments //
        //결제 시스템에서 승인 이벤트가 발생하면 상점 관리 컨텍스트에서 주문을 접수하도록 합니다.

        // Sample Logic //
        CookingOrder.handlePaymentApproval(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='PaymentApproved'"
    )
    public void wheneverPaymentApproved_AcceptOrderOnPaymentApproved(
        @Payload PaymentApproved paymentApproved
    ) {
        PaymentApproved event = paymentApproved;
        System.out.println(
            "\n\n##### listener AcceptOrderOnPaymentApproved : " +
            paymentApproved +
            "\n\n"
        );

        // Comments //
        //결제가 승인되면 상점에서 주문을 확인하고 수락할 수 있도록 전달하는 정책입니다.

        // Sample Logic //
        CookingOrder.acceptOrderOnPaymentApproved(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderAccepted'"
    )
    public void wheneverOrderAccepted_StartCookingProcess(
        @Payload OrderAccepted orderAccepted
    ) {
        OrderAccepted event = orderAccepted;
        System.out.println(
            "\n\n##### listener StartCookingProcess : " + orderAccepted + "\n\n"
        );

        // Comments //
        //상점 주인이 주문을 수락하면 실제 요리 작업이 시작되도록 프로세스를 연결합니다.

        // Sample Logic //
        CookingProcess.startCookingProcess(event);
    }

    @StreamListener(
        value = KafkaProcessor.INPUT,
        condition = "headers['type']=='OrderPlaced'"
    )
    public void wheneverOrderPlaced_StoreOrderReceptionPolicy(
        @Payload OrderPlaced orderPlaced
    ) {
        OrderPlaced event = orderPlaced;
        System.out.println(
            "\n\n##### listener StoreOrderReceptionPolicy : " +
            orderPlaced +
            "\n\n"
        );

        // Comments //
        //주문이 정상적으로 생성되면 상점의 요리 관리 시스템으로 주문 정보를 전달하여 요리 준비를 시작할 수 있게 합니다.

        // Sample Logic //
        CookingOrder.storeOrderReceptionPolicy(event);
    }
}
//>>> Clean Arch / Inbound Adaptor
