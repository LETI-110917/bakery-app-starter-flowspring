package com.vaadin.starter.bakery.backend.data;

import java.util.LinkedHashMap;
import java.util.List;

import com.vaadin.starter.bakery.backend.data.entity.Product;

/**
 * Holds data for the dashboard view, including delivery statistics, 
 * monthly and yearly deliveries, sales per month, and product delivery counts.
 * <p>
 * This class provides getters and setters for all dashboard-related statistics.
 */
public class DashboardData {

    /**
     * Statistics about deliveries, such as total delivered, pending, etc.
     */
    private DeliveryStats deliveryStats;

    /**
     * List of delivery counts for each day of the current month.
     */
    private List<Number> deliveriesThisMonth;

    /**
     * List of delivery counts for each month of the current year.
     */
    private List<Number> deliveriesThisYear;

    /**
     * Sales statistics per month, where each row corresponds to a month
     * and columns may represent various sales metrics.
     */
    private Number[][] salesPerMonth;

    /**
     * Map of products to the number of deliveries for each product.
     * The order of products is preserved.
     */
    private LinkedHashMap<Product, Integer> productDeliveries;

    /**
     * Returns the delivery statistics.
     *
     * @return the delivery statistics
     */
    public DeliveryStats getDeliveryStats() {
        return deliveryStats;
    }

    /**
     * Sets the delivery statistics.
     *
     * @param deliveryStats the delivery statistics to set
     */
    public void setDeliveryStats(DeliveryStats deliveryStats) {
        this.deliveryStats = deliveryStats;
    }

    /**
     * Returns the list of deliveries for each day of the current month.
     *
     * @return deliveries this month
     */
    public List<Number> getDeliveriesThisMonth() {
        return deliveriesThisMonth;
    }

    /**
     * Sets the list of deliveries for each day of the current month.
     *
     * @param deliveriesThisMonth the list to set
     */
    public void setDeliveriesThisMonth(List<Number> deliveriesThisMonth) {
        this.deliveriesThisMonth = deliveriesThisMonth;
    }

    /**
     * Returns the list of deliveries for each month of the current year.
     *
     * @return deliveries this year
     */
    public List<Number> getDeliveriesThisYear() {
        return deliveriesThisYear;
    }

    /**
     * Sets the list of deliveries for each month of the current year.
     *
     * @param deliveriesThisYear the list to set
     */
    public void setDeliveriesThisYear(List<Number> deliveriesThisYear) {
        this.deliveriesThisYear = deliveriesThisYear;
    }

    /**
     * Sets the sales statistics per month.
     *
     * @param salesPerMonth a 2D array of sales statistics to set
     */
    public void setSalesPerMonth(Number[][] salesPerMonth) {
        this.salesPerMonth = salesPerMonth;
    }

    /**
     * Returns the sales statistics for a specific month.
     *
     * @param i the index of the month
     * @return an array of sales numbers for the month
     */
    public Number[] getSalesPerMonth(int i) {
        return salesPerMonth[i];
    }

    /**
     * Returns a map of products to their delivery counts.
     *
     * @return map of product deliveries
     */
    public LinkedHashMap<Product, Integer> getProductDeliveries() {
        return productDeliveries;
    }

    /**
     * Sets the map of products to their delivery counts.
     *
     * @param productDeliveries the map to set
     */
    public void setProductDeliveries(LinkedHashMap<Product, Integer> productDeliveries) {
        this.productDeliveries = productDeliveries;
    }

}
