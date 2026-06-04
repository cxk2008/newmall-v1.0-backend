package com.itye.mall.controller;

import com.itye.mall.common.response.ApiResponse;
import com.itye.mall.dto.shipment.ShipOrderRequest;
import com.itye.mall.security.AuthenticatedUser;
import com.itye.mall.service.ShipmentService;
import com.itye.mall.vo.shipment.ShipmentVO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/orders")
public class AdminShipmentController {
    private final ShipmentService shipmentService;

    public AdminShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @PostMapping("/{orderId}/ship")
    public ApiResponse<ShipmentVO> ship(@AuthenticationPrincipal AuthenticatedUser user,
                                        @PathVariable Long orderId,
                                        @RequestBody ShipOrderRequest request) {
        return ApiResponse.ok(shipmentService.ship(user.getId(), orderId, request));
    }
}
