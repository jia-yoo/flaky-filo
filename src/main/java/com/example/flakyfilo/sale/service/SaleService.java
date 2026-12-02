package com.example.flakyfilo.sale.service;

import com.example.flakyfilo.sale.enums.SaleChannel;
import com.example.flakyfilo.product.entity.Product;
import com.example.flakyfilo.product.repository.ProductRepository;
import com.example.flakyfilo.sale.dto.SaleCreateRequest;
import com.example.flakyfilo.sale.dto.SaleResponse;
import com.example.flakyfilo.sale.dto.SaleUpdateRequest;
import com.example.flakyfilo.sale.entity.Sale;
import com.example.flakyfilo.sale.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<SaleResponse> getSales(LocalDate date, SaleChannel channel) {

        List<Sale> sales = channel == null
                ? saleRepository.findAllBySaleDate(date)
                : saleRepository.findAllBySaleDateAndChannel(date, channel);

        return sales.stream().map(this::toResponse).toList();
    }

    @Transactional
    public SaleResponse createSale(SaleCreateRequest request) {
        if (request.saleDate().isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }

        Product product = productRepository.findById(request.productId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if(saleRepository.existsByProductIdAndSaleDateAndChannel(request.productId(), request.saleDate(), request.channel())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        Sale sale = saleRepository.save(
                new Sale(product, request.saleDate(), request.channel(), request.quantity(), request.salesAmount())
                );

        return toResponse(sale);
    }

    @Transactional
    public SaleResponse updateSale(Long id, SaleUpdateRequest request) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        sale.updateSale(request.quantity(), request.salesAmount());

        saleRepository.flush();

        return toResponse(sale);
    }

    @Transactional
    public void deleteSale(Long id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        saleRepository.delete(sale);
    }

    private SaleResponse toResponse(Sale sale) {
        return new SaleResponse(
                sale.getId(),
                sale.getProduct().getId(),
                sale.getProduct().getName(),
                sale.getSaleDate(),
                sale.getChannel(),
                sale.getQuantity(),
                sale.getSalesAmount(),
                sale.getCreatedAt(),
                sale.getUpdatedAt()
        );
    }
}
