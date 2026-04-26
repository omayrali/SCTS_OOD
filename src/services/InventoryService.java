/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import patterns.chainOfResponsibility.ILowStockHandler;
import patterns.chainOfResponsibility.ManufacturerHandler;
import patterns.chainOfResponsibility.WarehouseManagerHandler;

/**
 *
 * @author Omayr
 */
public class InventoryService {

	private final ILowStockHandler lowStockHandlerChain;

	public InventoryService() {
		ILowStockHandler warehouseManagerHandler = new WarehouseManagerHandler();
		ILowStockHandler manufacturerHandler = new ManufacturerHandler();

		warehouseManagerHandler.setSuccessor(manufacturerHandler);
		this.lowStockHandlerChain = warehouseManagerHandler;
	}

	public void checkLowStock(int goodId, int quantity) {
		if (quantity < 30) {
			lowStockHandlerChain.handleAlert(goodId, quantity);
		}
	}
}
