package com.smart_inventory_tracker;

public class Item 
	{
		private Integer itemid;
		private String itemName;
		private Integer stockCount;
		public Integer getItemid() {
			return itemid;
		}
		public void setItemid(Integer itemid) {
			this.itemid = itemid;
		}
		public String getItemName() {
			return itemName;
		}
		public void setItemName(String itemName) {
			this.itemName = itemName;
		}
		public Integer getStockCount() {
			return stockCount;
		}
		public void setStockCount(Integer stockCount) {
			this.stockCount = stockCount;
		}
		public Item(Integer itemid, String itemName, Integer stockCount) {
			super();
			this.itemid = itemid;
			this.itemName = itemName;
			this.stockCount = stockCount;
		}
		public Item() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
	}
