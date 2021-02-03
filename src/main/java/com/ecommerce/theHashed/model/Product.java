package com.ecommerce.theHashed.model;

import java.io.Serializable;

import javax.persistence.*;

import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;
import java.sql.Timestamp;


/**
 * The persistent class for the products database table.
 * 
 */
@Entity
@Table(name="products")
@TypeDef(name = "json", typeClass = JsonBinaryType.class)
public class Product implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Override
	public int hashCode() {
		return id.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof CustomerCurrency)) {
			return false;
		}
		CustomerCurrency other = (CustomerCurrency) obj;
		return getId().equals(other.getId());
	}

	@Column(name="created_at")
	private Timestamp createdAt;

	private String description;

	private Integer discount;

	private String name;

	private Integer price;

	@Column(name="products_status")
	private String productsStatus;

	private Integer quantity;

	@Type( type = "json" )
	@Column (nullable = true, columnDefinition = "jsonb")
	private ProductOption sizecoloroption;

	@Column(name="updated_at")
	private Timestamp updatedAt;

	private Integer weight;

	//bi-directional many-to-one association to Collection
	@ManyToOne
	@JoinColumn(name="collection")
	private Collection collection;

	//bi-directional many-to-one association to CustomerAccount
	@ManyToOne
	@JoinColumn(name="created_by")
	private CustomerAccount customerAccount1;

	//bi-directional many-to-one association to CustomerAccount
	@ManyToOne
	@JoinColumn(name="updated_by")
	private CustomerAccount customerAccount2;

	//bi-directional many-to-one association to Media
	@ManyToOne
	@JoinColumn(name="main_media")
	private Media media1;

	//bi-directional many-to-one association to Media
	@ManyToOne
	@JoinColumn(name="media_item")
	private Media media2;

	public Product() {
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Timestamp getCreatedAt() {
		return this.createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getDiscount() {
		return this.discount;
	}

	public void setDiscount(Integer discount) {
		this.discount = discount;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getPrice() {
		return this.price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public String getProductsStatus() {
		return this.productsStatus;
	}

	public void setProductsStatus(String productsStatus) {
		this.productsStatus = productsStatus;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public ProductOption getSizecoloroption() {
		return sizecoloroption;
	}

	public void setSizecoloroption(ProductOption sizecoloroption) {
		this.sizecoloroption = sizecoloroption;
	}

	public Timestamp getUpdatedAt() {
		return this.updatedAt;
	}

	public void setUpdatedAt(Timestamp updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Integer getWeight() {
		return this.weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}

	public Collection getCollection() {
		return this.collection;
	}

	public void setCollection(Collection collection) {
		this.collection = collection;
	}

	public CustomerAccount getCustomerAccount1() {
		return this.customerAccount1;
	}

	public void setCustomerAccount1(CustomerAccount customerAccount1) {
		this.customerAccount1 = customerAccount1;
	}

	public CustomerAccount getCustomerAccount2() {
		return this.customerAccount2;
	}

	public void setCustomerAccount2(CustomerAccount customerAccount2) {
		this.customerAccount2 = customerAccount2;
	}

	public Media getMedia1() {
		return this.media1;
	}

	public void setMedia1(Media media1) {
		this.media1 = media1;
	}

	public Media getMedia2() {
		return this.media2;
	}

	public void setMedia2(Media media2) {
		this.media2 = media2;
	}

}