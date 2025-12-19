package com.Ebanking.util;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.Ebanking.dto.RazorpayDto;
import com.Ebanking.exception.PaymentFailedException;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;



@Component
public class PaymentUtil {

	@Value("${RAZORPAY_KEY}")
	private String key;
	@Value("${RAZORPAY_SECRET}")
	private String secret;
//	
//	static String key = "rzp_test_RaPsJq0rZSFWD1";
//	static String  secret= "Z00swacFGMgyE71JVvGuB0FP";

	public RazorpayDto createOrder(Double amount) {
		try {
			RazorpayClient razorpay = new RazorpayClient(key, secret);
			JSONObject orderRequest = new JSONObject();
			orderRequest.put("amount", amount * 100);
			orderRequest.put("currency", "INR");
			Order order = razorpay.orders.create(orderRequest);
			return new RazorpayDto(order.get("id"), amount * 100, key, "INR");
		} catch (RazorpayException e) {
			e.printStackTrace();
			throw new PaymentFailedException("Failed to Initialize Payment , We are Working Will fix ASAP");
		}

	}

}