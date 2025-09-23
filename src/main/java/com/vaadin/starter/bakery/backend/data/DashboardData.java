package com.vaadin.starter.bakery.backend.data;

import java.util.LinkedHashMap;
import java.util.List;

import com.vaadin.starter.bakery.backend.data.entity.Product;

/**
 * Represents the aggregated data for the dashboard view of the Bakery application.
 * <p>
 * This class encapsulates the statistics and data necessary to populate the
 * dashboard, including delivery statistics, deliveries by month and year,
 * sales per month, and product delivery counts.
 * </p>
 *
 * @author LETI-110917
 */
public class DashboardData {

    /**
     * Delivery statistics for the dashboard.
     */
    private DeliveryStats deliveryStats;

    /**
     * List of deliveries made in the current month.
     */
    private List<Number> deliveriesThisMonth;

    /**
     * List of deliveries made in the current year.
     */
    private List<Number> deliveriesThisYear;

    /**
     * 2D array representing sales per month.
     * Each row typically corresponds to a month, and each column to a specific sales metric.
     */
    private Number[][] salesPerMonth;

    /**
     * Map of products to the number of their deliveries.
     * Maintains insertion order.
     */
    private LinkedHashMap<Product, Integer> productDeliveries;

    /**
     * Gets the delivery statistics for the dashboard.
     *
     * @return the delivery statistics
     */
    public DeliveryStats getDeliveryStats() {
        return deliveryStats;
    }

    /**
     * Sets the delivery statistics for the dashboard.
     *
     * @param deliveryStats the delivery statistics to set
     */
    public void setDeliveryStats(DeliveryStats deliveryStats) {
        this.deliveryStats = deliveryStats;
    }

    /**
     * Gets the list of deliveries made in the current month.
     *
     * @return the deliveries for the current month
     */
    public List<Number> getDeliveriesThisMonth() {
        return deliveriesThisMonth;
    }

    /**
     * Sets the list of deliveries made in the current month.
     *
     * @param deliveriesThisMonth the deliveries for the current month to set
     */
    public void setDeliveriesThisMonth(List<Number> deliveriesThisMonth) {
        this.deliveriesThisMonth = deliveriesThisMonth;
    }

    /**
     * Gets the list of deliveries made in the current year.
     *
     * @return the deliveries for the current year
     */
    public List<Number> getDeliveriesThisYear() {
        return deliveriesThisYear;
    }

    /**
     * Sets the list of deliveries made in the current year.
     *
     * @param deliveriesThisYear the deliveries for the current year to set
     */
    public void setDeliveriesThisYear(List<Number> deliveriesThisYear) {
        this.deliveriesThisYear = deliveriesThisYear;
    }

    /**
     * Sets the sales data per month.
     *
     * @param salesPerMonth a 2D array where each row represents a month and columns represent metrics
     */
    public void setSalesPerMonth(Number[][] salesPerMonth) {
        this.salesPerMonth = salesPerMonth;
    }

*

